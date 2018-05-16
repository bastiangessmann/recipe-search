package de.schulprojekt.utils;

import de.schulprojekt.mvc.model.RecipeForm;
import org.apache.commons.text.WordUtils;
import org.thymeleaf.util.NumberUtils;

import java.util.Locale;

/**
 * Utility functions for the application
 *
 * @author Bastian Gessmann
 */
public class AppUtils {

    /**
     * Formats the given {@code RecipeForm} by capitalizing the recipe name and the ingredients
     *
     * @param recipeForm the object whose attribute values are going to be formatted
     */
    public static void formatData(RecipeForm recipeForm) {
        //Ingredients
        recipeForm.getIngredients().forEach(ingredient -> ingredient.setIngredient(WordUtils.capitalize(ingredient.getIngredient())));

        //Recipe name
        recipeForm.setRecipeName(WordUtils.capitalize(recipeForm.getRecipeName()));
    }

    /**
     * Returns the time difference between the given start parameter and the system's current time in seconds
     * @param start the time when the timer was started
     * @return the time difference between the given start parameter and the system's current time in seconds
     */
    private static float getElapsedTimeInSecs(long start) {
        long elapsedTimeMillis = System.currentTimeMillis() - start;
        return elapsedTimeMillis / 1000F;
    }

    /**
     * Returns the time difference between the given start parameter and the system's current time in seconds with the appropriate unit
     * @param start the time when the timer was started
     * @return the time difference between the given start parameter and the system's current time in seconds with the appropriate unit
     */
    public static String getTimeInSecsAsString(long start, Locale locale) {
        return NumberUtils.format(getElapsedTimeInSecs(start), 1, 2, locale) + " s";
    }

    /**
     * Builds the url that is used to display a recipe
     *
     * @param recipeId   id of the recipe
     * @param recipeName name of the recipe
     * @return the url that is used to display a recipe
     */
    public static String buildRecipeUrl(Integer recipeId, String recipeName) {
        String urlRecipeName = recipeName.replaceAll(" ", "-");
        return "/recipe/" + recipeId + '/' + urlRecipeName;
    }

}
