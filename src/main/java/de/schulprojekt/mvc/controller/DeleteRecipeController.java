package de.schulprojekt.mvc.controller;

import de.schulprojekt.service.RecipeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * Handles requests to delete a recipe
 *
 * @author Bastian Gessmann
 */
@Controller
public class DeleteRecipeController {

    private final RecipeService recipeService;

    @Autowired
    public DeleteRecipeController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    @PostMapping("/recipe/delete/{id}")
    public ResponseEntity deleteRecipe(@PathVariable("id") Integer recipeId) {
        return recipeService.deleteRecipe(recipeId)
                ? ResponseEntity.ok().build()
                : ResponseEntity.notFound().build();
    }
}
