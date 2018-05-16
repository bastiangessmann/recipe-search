package de.schulprojekt.dao;

import de.schulprojekt.mvc.model.IngredientModel;
import de.schulprojekt.mvc.model.RecipeForm;
import de.schulprojekt.mvc.model.RecipeModel;
import de.schulprojekt.mvc.model.RecipePreviewModel;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * A MySql implementation of {@link RecipeDao}
 *
 * @author Bastian Gessmann
 */

@Repository
@Log4j2
public class RecipeDaoMysqlImpl implements RecipeDao {

    private final DriverManagerDataSource dataSource;

    @Autowired
    public RecipeDaoMysqlImpl(DriverManagerDataSource dataSource) {
        this.dataSource = dataSource;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Integer saveRecipe(RecipeForm recipeForm) {
        Integer recipeId = null;
        try (Connection connection = dataSource.getConnection()) {
            String INSERT_RECIPE = "INSERT INTO `new_schema`.`RECIPE` (`RECIPE_NAME`, `RECIPE_PREPARATION`, `RECIPE_DESCRIPTION`, `RECIPE_IMG`) VALUES (?, ?, ?, ?);";
            PreparedStatement preparedStatement = connection.prepareStatement(INSERT_RECIPE, Statement.RETURN_GENERATED_KEYS);
            preparedStatement.setString(1, recipeForm.getRecipeName());
            preparedStatement.setString(2, recipeForm.getPreparation());
            preparedStatement.setString(3, recipeForm.getDescription());
            preparedStatement.setString(4, recipeForm.getImgUrl());
            preparedStatement.executeUpdate();
            ResultSet rs = preparedStatement.getGeneratedKeys();
            if (rs.next()) {
                recipeId = rs.getInt(1);
            }
        } catch (SQLException e) {
            log.error("Error while trying to insert recipeForm into DB: " + recipeForm.toString(), e);
        }
        return recipeId;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void saveIngredients(List<IngredientModel> ingredients) {
        try (Connection connection = dataSource.getConnection()) {
            ingredients.forEach(ingredient -> saveIngredient(connection, ingredient));
        } catch (SQLException e) {
            log.error("Error while trying to insert ingredients into DB: " + ingredients.toString(), e);

        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int countIngredientsByIngredientName(String ingredientName) {
        int count = 0;
        try (Connection connection = dataSource.getConnection()) {
            String COUNT_INGREDIENTS_BY_INGREDIENT_NAME = "SELECT count(INGREDIENT) FROM new_schema.RECIPE_INGREDIENTS WHERE INGREDIENT = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(COUNT_INGREDIENTS_BY_INGREDIENT_NAME);
            preparedStatement.setString(1, ingredientName);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                count = resultSet.getInt(1);
            }
        } catch (SQLException e) {
            log.error("Error while trying to get the ingredientCount by ingredientName matching ingredientName:" + ingredientName, e);
        }
        return count;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void saveRecipeAttributes(Integer recipeId, List<IngredientModel> ingredients) {
        try (Connection connection = dataSource.getConnection()) {
            ingredients.forEach(ingredient -> saveRecipeAttribute(connection, recipeId, ingredient));
        } catch (Exception e) {
            log.error("Error while trying to insert recipeAttributes into DB for recipeId: " + recipeId + " and ingredients: " + ingredients.toString(), e);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public RecipeModel getRecipe(Integer recipeId) {
        RecipeModel recipe = null;

        try (Connection connection = dataSource.getConnection()) {
            //RECIPE
            String SELECT_RECIPE_BY_RECIPE_ID = "SELECT RECIPE_ID, RECIPE_NAME, RECIPE_PREPARATION, RECIPE_DESCRIPTION, RECIPE_IMG from new_schema.RECIPE WHERE RECIPE_ID = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(SELECT_RECIPE_BY_RECIPE_ID);
            preparedStatement.setInt(1, recipeId);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                recipe = mapRecipe(resultSet);
            }

            if (recipe != null) {
                //INGREDIENTS
                String SELECT_INGREDIENTS_BY_RECIPE_ID = "SELECT INGREDIENT_ID, AMOUNT, INGREDIENT FROM new_schema.RECIPE_ATTRIBUTES RA JOIN new_schema.RECIPE_INGREDIENTS RI ON RI.INGREDIENTS_ID = RA.INGREDIENT_ID WHERE RECIPE_ID = ?";
                preparedStatement = connection.prepareStatement(SELECT_INGREDIENTS_BY_RECIPE_ID);
                preparedStatement.setInt(1, recipeId);
                resultSet = preparedStatement.executeQuery();
                List<IngredientModel> ingredients = new ArrayList<>();
                while (resultSet.next()) {
                    ingredients.add(mapIngredient(resultSet));
                }
                recipe.setIngredients(ingredients);
            }

        } catch (SQLException e) {
            log.error("Error while trying to get a recipe with recipeId: " + recipeId, e);

        }
        return recipe;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Set<Integer> ingredientSearch(List<String> ingredients) {
        Set<Integer> recipeIds = new HashSet<>();

        //Prepare Parameters
        for (int i = 0; i < ingredients.size(); i++) {
            StringBuilder replaceMent = new StringBuilder(ingredients.get(i));
            replaceMent.insert(0, "%");
            replaceMent.append("%");
            ingredients.set(i, replaceMent.toString());
        }

        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(buildIngredientSearchQuery(ingredients));
            for (int i = 0; i < ingredients.size(); i++) {
                preparedStatement.setString(i + 1, ingredients.get(i));
            }

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                recipeIds.add(resultSet.getInt("RECIPE_ID"));
            }
        } catch (SQLException e) {
            log.error("Error while trying to search recipes for the following ingredients: " + ingredients.toString(), e);
        }
        return recipeIds;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<RecipePreviewModel> getAllRecipePreviews() {
        List<RecipePreviewModel> recipePreviewModelList = new ArrayList<>();

        try (Connection connection = dataSource.getConnection()) {
            String GET_ALL_RECIPES = "SELECT RECIPE_ID, RECIPE_NAME, RECIPE_DESCRIPTION, RECIPE_IMG FROM `new_schema`.`RECIPE`;";
            PreparedStatement preparedStatement = connection.prepareStatement(GET_ALL_RECIPES);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                recipePreviewModelList.add(mapRecipePreview(resultSet));
            }
        } catch (SQLException e) {
            log.error("Error while trying to get all recipe previews", e);
        }
        return recipePreviewModelList;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<RecipePreviewModel> getRecipePreviewsForIds(List<Integer> recipeIds) {
        List<RecipePreviewModel> recipePreviewModelList = new ArrayList<>();

        try (Connection connection = dataSource.getConnection()) {
            String GET_ALL_RECIPES = "SELECT RECIPE_ID, RECIPE_NAME, RECIPE_DESCRIPTION, RECIPE_IMG FROM `new_schema`.`RECIPE` WHERE RECIPE_ID = ?;";

            recipeIds.forEach(id -> {
                try {
                    PreparedStatement preparedStatement = connection.prepareStatement(GET_ALL_RECIPES);
                    preparedStatement.setInt(1, id);
                    ResultSet resultSet = preparedStatement.executeQuery();
                    while (resultSet.next()) {
                        recipePreviewModelList.add(mapRecipePreview(resultSet));
                    }
                } catch (SQLException e) {
                    log.error("Error while trying to get read the resultSet following recipeId: " + id, e);
                }
            });
        } catch (SQLException e) {
            log.error("Error while trying to get recipe previews for the following recipeIds: " + recipeIds, e);
        }
        return recipePreviewModelList;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean deleteAllData() {
        boolean success = false;
        try (Connection connection = dataSource.getConnection()) {
            connection.prepareStatement("DELETE FROM new_schema.RECIPE_ATTRIBUTES;").execute();
            connection.prepareStatement("DELETE FROM new_schema.RECIPE_INGREDIENTS;").execute();
            connection.prepareStatement("DELETE FROM new_schema.RECIPE;").execute();
            success = true;
        } catch (SQLException e) {
            log.error("Error while trying to delete all the data in the database");
        }
        return success;
    }

    private final String DELETE_RECIPE_ATTRIBUTES_FOR_RECIPE_ID = "DELETE FROM new_schema.RECIPE_ATTRIBUTES WHERE RECIPE_ID = ?;";

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean deleteRecipe(Integer recipeId) {
        boolean success = false;

        try (Connection connection = dataSource.getConnection()) {
            //RECIPE_ATTRIBUTES
            PreparedStatement preparedStatement = connection.prepareStatement(DELETE_RECIPE_ATTRIBUTES_FOR_RECIPE_ID);
            preparedStatement.setInt(1, recipeId);
            preparedStatement.executeUpdate();

            //RECIPE
            preparedStatement = connection.prepareStatement("DELETE FROM new_schema.RECIPE WHERE RECIPE_ID = ?;");
            preparedStatement.setInt(1, recipeId);
            preparedStatement.executeUpdate();

            success = true;

        } catch (SQLException e) {
            log.error("Error while trying to delete a recipe for the following recipeId: " + recipeId, e);
        }
        return success;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean updateRecipe(Integer id, RecipeForm recipeForm) {
        boolean success = false;

        try (Connection connection = dataSource.getConnection()) {
            String UPDATE_RECIPE = "UPDATE new_schema.RECIPE SET " +
                    "RECIPE_NAME = ?, " +
                    "RECIPE_PREPARATION = ?, " +
                    "RECIPE_DESCRIPTION = ?, " +
                    "RECIPE_IMG = ? " +
                    "WHERE RECIPE_ID = ? ";
            //UPDATE RECIPE
            PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_RECIPE);
            preparedStatement.setString(1, recipeForm.getRecipeName());
            preparedStatement.setString(2, recipeForm.getPreparation());
            preparedStatement.setString(3, recipeForm.getDescription());
            preparedStatement.setString(4, recipeForm.getImgUrl());
            preparedStatement.setInt(5, id);
            preparedStatement.executeUpdate();

            //DELETE RECIPE_ATTRIBUTES
            preparedStatement = connection.prepareStatement(DELETE_RECIPE_ATTRIBUTES_FOR_RECIPE_ID);
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();

            //INSERT INGREDIENTS and RECIPE_ATTRIBUTES
            recipeForm.getIngredients().forEach(ingredient -> {
                saveIngredient(connection, ingredient);
                saveRecipeAttribute(connection, id, ingredient);
            });

            success = true;
        } catch (SQLException e) {
            log.error("Error while trying to update a recipe for recipeId: " + id + " and the following recipeForm : " + recipeForm, e);
        }

        return success;
    }

    /**
     * Saves the given ingredient in the database
     *
     * @param connection the current connection
     * @param ingredient the object that is going to be saved in the database
     * @return true on success
     */
    private boolean saveIngredient(Connection connection, IngredientModel ingredient) {
        boolean success = false;
        boolean ingredientExists = countIngredientsByIngredientName(ingredient.getIngredient()) > 0;

        if (!ingredientExists) {
            //If ingredient does not exist -> insert into db
            try {
                String INSERT_INGREDIENT = "INSERT INTO `new_schema`.`RECIPE_INGREDIENTS` (`INGREDIENT`) VALUE (?);";
                PreparedStatement preparedStatement = connection.prepareStatement(INSERT_INGREDIENT, Statement.RETURN_GENERATED_KEYS);
                preparedStatement.setString(1, ingredient.getIngredient());
                preparedStatement.executeUpdate();

                ResultSet rs = preparedStatement.getGeneratedKeys();
                if (rs.next()) {
                    ingredient.setId(rs.getInt(1));
                }
                success = true;
            } catch (SQLException e) {
                log.error("Error while trying to insert ingredient into DB: " + ingredient.toString(), e);

            }
        } else {
            //Else -> don't insert ingredient but set id from existing ingredient
            ingredient.setId(getIngredientId(connection, ingredient.getIngredient()));
        }
        return success;
    }

    /**
     * Returns the ingredientId that matches the given ingredientName
     *
     * @param connection     the current connection
     * @param ingredientName used to match against the data in the database
     * @return the ingredientId that matches the given ingredientName, returns a default value of {@code -1} if none could be found
     */
    private int getIngredientId(Connection connection, String ingredientName) {
        int id = -1;
        try {
            String SELECT_INGREDIENT_ID_BY_INGREDIENT_NAME = "SELECT INGREDIENTS_ID FROM new_schema.RECIPE_INGREDIENTS WHERE INGREDIENT = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(SELECT_INGREDIENT_ID_BY_INGREDIENT_NAME);
            preparedStatement.setString(1, ingredientName);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                id = resultSet.getInt(1);
            }
        } catch (SQLException e) {
            log.error("Error while trying to get the ingredientId for ingredientName: " + ingredientName, e);
        }
        return id;
    }

    /**
     * Saves the recipe attributes in the database and returns true on success
     *
     * @param connection the current connection
     * @param recipeId   the id associated with the attributes
     * @param ingredient holds the attributes that will be saved
     * @return true on success
     */
    private boolean saveRecipeAttribute(Connection connection, Integer recipeId, IngredientModel ingredient) {
        boolean success = false;
        try {
            String INSERT_RECIPE_ATTRIBUTES = "INSERT INTO `new_schema`.`RECIPE_ATTRIBUTES` (RECIPE_ID, INGREDIENT_ID, AMOUNT) VALUES (?, ?, ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(INSERT_RECIPE_ATTRIBUTES);
            preparedStatement.setInt(1, recipeId);
            preparedStatement.setInt(2, ingredient.getId());
            preparedStatement.setString(3, ingredient.getAmount());
            preparedStatement.executeUpdate();
            success = true;
        } catch (SQLException e) {
            log.error("Error while trying to insert recipeAttribute into DB for recipeId: " + recipeId + " and ingredient: " + ingredient.toString(), e);
        }
        return success;
    }

    /**
     * Builds the search query for the ingredientSearch.
     * The query will be extended for every given ingredient after the first one
     *
     * @param ingredients hold the attributes that will be used in the query
     * @return the built query
     */
    private String buildIngredientSearchQuery(List<String> ingredients) {
        //Build Search Query
        StringBuilder DEFAULT_SEARCH = new StringBuilder("SELECT RECIPE_ID FROM (SELECT R.RECIPE_ID, GROUP_CONCAT(INGREDIENT separator ', ') AS INGREDIENT_LIST " +
                "FROM RECIPE_ATTRIBUTES RA JOIN RECIPE_INGREDIENTS RI ON RA.INGREDIENT_ID = RI.INGREDIENTS_ID " +
                "JOIN RECIPE R ON R.RECIPE_ID = RA.RECIPE_ID GROUP BY R.RECIPE_ID) AS RECIPE " +
                "WHERE INGREDIENT_LIST LIKE ?");

        if (ingredients.size() > 1) {
            for (int i = 0; i < ingredients.size() - 1; i++) {
                DEFAULT_SEARCH.append(" AND INGREDIENT_LIST LIKE ?");
            }
        }

        return DEFAULT_SEARCH.toString();
    }

    /**
     * Maps the resultSet to a {@code RecipeModel} and returns it
     *
     * @param resultSet holds the attributes that will be mapped to the returned object
     * @return the mapped {@code RecipeModel} on success, otherwise {@code null} will be returned
     */
    private RecipeModel mapRecipe(ResultSet resultSet) {
        RecipeModel recipeModel = null;
        try {
            recipeModel = RecipeModel.builder()
                    .id(resultSet.getInt("RECIPE_ID"))
                    .recipeName(resultSet.getString("RECIPE_NAME"))
                    .preparation(resultSet.getString("RECIPE_PREPARATION"))
                    .description(resultSet.getString("RECIPE_DESCRIPTION"))
                    .imgUrl(resultSet.getString("RECIPE_IMG"))
                    .build();
        } catch (SQLException e) {
            log.error("Error while trying to map a Resultset: " + resultSet.toString() + " onto an IngredientModel", e);
        }

        return recipeModel;
    }

    /**
     * Maps the resultSet to a {@code IngredientModel} and returns it
     *
     * @param resultSet holds the attributes that will be mapped to the returned object
     * @return the mapped {@code IngredientModel} on success, otherwise {@code null} will be returned
     */
    private IngredientModel mapIngredient(ResultSet resultSet) {
        IngredientModel ingredient = null;
        try {
            ingredient = IngredientModel.builder()
                    .id(resultSet.getInt("INGREDIENT_ID"))
                    .ingredient(resultSet.getString("INGREDIENT"))
                    .amount(resultSet.getString("AMOUNT"))
                    .build();
        } catch (SQLException e) {
            log.error("Error while trying to map Resultset: " + resultSet.toString() + " onto an Ingredient", e);
        }
        return ingredient;
    }

    /**
     * Maps the resultSet to a {@code RecipePreviewModel} and returns it
     *
     * @param resultSet holds the attributes that will be mapped to the returned object
     * @return the mapped {@code RecipePreviewModel} on success, otherwise {@code null} will be returned
     */
    private RecipePreviewModel mapRecipePreview(ResultSet resultSet) {
        RecipePreviewModel recipePreviewModel = null;
        try {
            recipePreviewModel = RecipePreviewModel.builder()
                    .recipeId(resultSet.getLong("RECIPE_ID"))
                    .recipeName(resultSet.getString("RECIPE_NAME"))
                    .recipeDescription(resultSet.getString("RECIPE_DESCRIPTION"))
                    .imgUrl(resultSet.getString("RECIPE_IMG"))
                    .build();
        } catch (SQLException e) {
            log.error("Error while trying to map Resultset: " + resultSet.toString() + " onto a RecipePreview", e);
        }
        return recipePreviewModel;
    }
}