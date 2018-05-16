package de.schulprojekt.mvc.controller;

import de.schulprojekt.Exception.RecipeNotFoundException;
import de.schulprojekt.mvc.model.RecipeModel;
import de.schulprojekt.service.RecipeService;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Handles requests to show a recipe detail page
 *
 * @author Bastian Gessmann
 */
@Controller
@Log4j2
public class RecipeDetailPageController {

    private final RecipeService recipeService;

    @Autowired
    public RecipeDetailPageController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    @GetMapping("/recipe/{id}/*")
    public String showRecipe(ModelMap modelMap, @PathVariable("id") Integer recipeId) {
        RecipeModel recipe = recipeService.getRecipe(recipeId);
        if (recipe == null) {
            RecipeNotFoundException e = new RecipeNotFoundException();
            log.warn("Error while trying to find a recipe with id: " + recipeId, e);
            throw e;
        }
        modelMap.put("recipe", recipe);
        return "recipedetailpage";
    }
}
