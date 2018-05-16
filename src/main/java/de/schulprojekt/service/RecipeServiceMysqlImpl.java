package de.schulprojekt.service;

import de.schulprojekt.dao.RecipeDao;
import de.schulprojekt.mvc.model.RecipeForm;
import de.schulprojekt.mvc.model.RecipeModel;
import de.schulprojekt.mvc.model.RecipePreviewModel;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * MySql implementation of {@link RecipeService}
 *
 * @author Bastian Gessmann
 */
@Service
public class RecipeServiceMysqlImpl implements RecipeService {

    private final RecipeDao recipeDao;

    @Autowired
    public RecipeServiceMysqlImpl(RecipeDao recipeDao) {
        this.recipeDao = recipeDao;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public RecipeModel getRecipe(Integer recipeId) {
        return recipeDao.getRecipe(recipeId);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<RecipePreviewModel> getAllRecipePreviews() {
        return recipeDao.getAllRecipePreviews();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Integer saveRecipe(RecipeForm recipeForm) {
        Integer recipeId = recipeDao.saveRecipe(recipeForm);
        recipeDao.saveIngredients(recipeForm.getIngredients());
        recipeDao.saveRecipeAttributes(recipeId, recipeForm.getIngredients());
        return recipeId;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean saveRecipes(List<RecipeForm> recipeForms) {
        List<Integer> recipeIds = new ArrayList<>();
        recipeForms.forEach(recipeForm -> recipeIds.add(saveRecipe(recipeForm)));
        return CollectionUtils.isNotEmpty(recipeIds);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean updateRecipe(Integer id, RecipeForm recipeForm) {
        return recipeDao.updateRecipe(id, recipeForm);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean deleteRecipe(Integer recipeId) {
        return recipeDao.deleteRecipe(recipeId);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean deleteAllData() {
        return recipeDao.deleteAllData();
    }
}