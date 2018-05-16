package de.schulprojekt.dao;

import de.schulprojekt.mvc.model.IngredientModel;
import de.schulprojekt.mvc.model.RecipeForm;
import de.schulprojekt.mvc.model.RecipeModel;
import de.schulprojekt.mvc.model.RecipePreviewModel;

import java.util.List;
import java.util.Set;

/**
 * Data Acces Object to provide data operations for Recipes
 *
 * @author Bastian Gessmann
 * @see RecipeModel
 * @see RecipeForm
 * @see IngredientModel
 * @see RecipePreviewModel
 */
public interface RecipeDao {

    /**
     * Returns the {@code RecipeModel} data transfer object that matches the given recipeId
     *
     * @param recipeId the given recipeId will be used to find the recipe
     * @return a Recipe Data Transfer Object that matches the given recipeId
     */
    RecipeModel getRecipe(Integer recipeId);

    /**
     * Returns all {@code RecipePreviewModel} data transfer objects
     *
     * @return all {@code RecipePreviewModel} data transfer objects
     */
    List<RecipePreviewModel> getAllRecipePreviews();

    /**
     * Returns the list of {@code RecipePreviewModel} data transfer objects that match the given list of recipeIds
     *
     * @param recipeIds the given recipeIds will be used to find the recipes
     * @return a list of {@code RecipePreviewModel} data transfer objects that match the given list of recipeIds
     */
    List<RecipePreviewModel> getRecipePreviewsForIds(List<Integer> recipeIds);

    /**
     * Saves the given form data and if successful the assigned id will be returned otherwise {@code null} will be rutrned
     *
     * @param recipeForm the recipeForm carries data that will be saved
     * @return the assigned id will be returned on success, otherwise {@code null} will be rutrned
     */
    Integer saveRecipe(RecipeForm recipeForm);

    /**
     * Updates the recipe that matches the given id with the given recipeForm attributes
     *
     * @param id         used to find the recipe that is going to be updated
     * @param recipeForm carries the data that is going to be updated
     * @return true on success
     */
    boolean updateRecipe(Integer id, RecipeForm recipeForm);

    /**
     * Deletes the recipe that matches the given id
     *
     * @param recipeId used to find the recipe that is going to be deleted
     * @return true on success
     */
    boolean deleteRecipe(Integer recipeId);

    /**
     * Saves a list of {@code IngredientModel}
     *
     * @param ingredients the ingredients that are going to be saved
     */
    void saveIngredients(List<IngredientModel> ingredients);

    /**
     * Saves the attributes associated with the recipe
     *
     * @param recipeId    used to find the recipeAttributes that are going to be saved
     * @param ingredients carry the data that is going to be saved
     */
    void saveRecipeAttributes(Integer recipeId, List<IngredientModel> ingredients);

    /**
     * Returns the number of ingredients that match the given ingredientName
     *
     * @param ingredientName is matched against the stored ingredients
     * @return the number of ingredients that match the given ingredientName
     */
    int countIngredientsByIngredientName(String ingredientName);

    /**
     * Performs a search in order to find recipes that contain the given list of ingredientNames
     * and returns a set of {@code Integer} that represent the matching recipeIds
     *
     * @param ingredients used to find
     * @return a set of {@code Integer} that represent the matching recipeIds
     */
    Set<Integer> ingredientSearch(List<String> ingredients);

    /**
     * Deletes all data
     *
     * @return true on success
     */
    boolean deleteAllData();
}
