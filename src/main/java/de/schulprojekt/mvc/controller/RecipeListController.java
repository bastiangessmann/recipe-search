package de.schulprojekt.mvc.controller;

import de.schulprojekt.service.RecipeService;
import de.schulprojekt.utils.AppUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Locale;

/**
 * Handles requests to show all recipes
 *
 * @author Bastian Gessmann
 */
@Controller
public class RecipeListController {

    private final RecipeService recipeService;

    @Autowired
    public RecipeListController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    @GetMapping("/recipelist")
    public String showAllRecipes(ModelMap modelMap, Locale locale) {
        long start = System.currentTimeMillis();
        modelMap.put("recipePreviews", recipeService.getAllRecipePreviews());
        modelMap.put("timeElapsed", AppUtils.getTimeInSecsAsString(start, locale));
        return "recipelist";
    }
}
