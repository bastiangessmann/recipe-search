package de.schulprojekt.mvc.controller;

import de.schulprojekt.mvc.model.IngredientModel;
import de.schulprojekt.mvc.model.RecipeForm;
import de.schulprojekt.service.RecipeService;
import de.schulprojekt.utils.AppUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles requests for creating a recipe
 *
 * @author Bastian Gessmann
 */
@Controller
public class CreateRecipeController {

    private final RecipeService recipeService;
    private final String uploadRecipe = "recipeupload";

    @Autowired
    public CreateRecipeController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    @GetMapping("/recipe/create")
    public String showCreate(HttpSession session, ModelMap model) {
        RecipeForm recipeForm = new RecipeForm();
        List<IngredientModel> ingredients = new ArrayList<>();
        ingredients.add(new IngredientModel());
        recipeForm.setIngredients(ingredients);
        model.put("recipeForm", recipeForm);
        session.setAttribute("recipeForm", recipeForm);
        return uploadRecipe;
    }

    @PostMapping("/recipe/create")
    public String submitRecipe(@Valid @ModelAttribute("recipeForm") RecipeForm recipeForm, BindingResult bindingResult, ModelMap modelMap) {
        String view;
        if (bindingResult.hasErrors()) {
            view = uploadRecipe;
        } else {
            AppUtils.formatData(recipeForm);
            Integer recipeId = recipeService.saveRecipe(recipeForm);
            view = "redirect:" + AppUtils.buildRecipeUrl(recipeId, recipeForm.getRecipeName());
            modelMap.clear();
        }
        return view;
    }
}
