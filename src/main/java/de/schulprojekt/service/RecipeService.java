package de.schulprojekt.service;

import de.schulprojekt.dao.RecipeDao;
import de.schulprojekt.mvc.model.RecipeForm;
import de.schulprojekt.mvc.model.RecipeModel;
import de.schulprojekt.mvc.model.RecipePreviewModel;

import java.util.List;


/**
 * Interface that is used to map application calls to the persistence layer
 *
 * @author Bastian Gessmann
 * @see de.schulprojekt.dao.RecipeDao
 */
public interface RecipeService {

    /**
     * Returns the {@code RecipeModel} data transfer object that matches the given recipeId
     *
     * @param recipeId the given recipeId will be used to find the recipe by the persistence layer
     * @return a Recipe Data Transfer Object that matches the given recipeId
     * @see de.schulprojekt.dao.RecipeDao#getRecipe(Integer)
     */
    RecipeModel getRecipe(Integer recipeId);

    /**
     * Returns all {@code RecipePreviewModel} data transfer objects
     *
     * @return all {@code RecipePreviewModel} data transfer objects
     * @see RecipeDao#getAllRecipePreviews()
     */
    List<RecipePreviewModel> getAllRecipePreviews();

    /**
     * Saves the given form data and if successful the assigned id will be returned otherwise {@code null} will be rutrned
     *
     * @param recipeForm the recipeForm carries data that will be saved
     * @return the assigned id will be returned on success, otherwise {@code null} will be rutrned
     * @see de.schulprojekt.dao.RecipeDao#saveRecipe(RecipeForm)
     */
    Integer saveRecipe(RecipeForm recipeForm);

    /**
     * Iterates over the given list of {@code RecipeForm} and calls the {@link #saveRecipe(RecipeForm)} function for each object in the list.
     *
     * @param recipeForms the list of objects that will be saved by the persistence layer
     * @return true on success
     * @see #saveRecipe(RecipeForm)
     */
    boolean saveRecipes(List<RecipeForm> recipeForms);

    /**
     * Updates the recipe that matches the given id with the given recipeForm attributes
     *
     * @param id         used to find the recipe that is going to be updated
     * @param recipeForm carries the data that is going to be updated
     * @return true on success
     * @see de.schulprojekt.dao.RecipeDao#updateRecipe(Integer, RecipeForm)
     */
    boolean updateRecipe(Integer id, RecipeForm recipeForm);

    /**
     * Deletes the recipe that matches the given id
     *
     * @param recipeId used to find the recipe that is going to be deleted
     * @return true on success
     * @see de.schulprojekt.dao.RecipeDao#deleteRecipe(Integer)
     */
    boolean deleteRecipe(Integer recipeId);

    /**
     * Deletes all data
     *
     * @return true on success
     * @see RecipeDao#deleteAllData()
     */
    boolean deleteAllData();
}
