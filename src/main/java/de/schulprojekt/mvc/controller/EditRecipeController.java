package de.schulprojekt.mvc.controller;

import de.schulprojekt.Exception.RecipeNotFoundException;
import de.schulprojekt.Exception.RecipeUpdateException;
import de.schulprojekt.mvc.model.RecipeForm;
import de.schulprojekt.mvc.model.RecipeModel;
import de.schulprojekt.service.RecipeService;
import de.schulprojekt.utils.AppUtils;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;

/**
 * Handles requests to edit a recipe
 *
 * @author Bastian Gessmann
 */
@Controller
@Log4j2
public class EditRecipeController {

    private final RecipeService recipeService;
    private final String editRecipe = "editrecipe";

    @Autowired
    public EditRecipeController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }


    @GetMapping("/recipe/edit/{id}")
    public String editRecipe(HttpSession session, ModelMap model, @PathVariable("id") Integer recipeId) {
        RecipeModel recipeModel = recipeService.getRecipe(recipeId);
        if (recipeModel == null) {
            RecipeNotFoundException e = new RecipeNotFoundException();
            log.warn("Error while trying to find a recipe with id: " + recipeId, e);
            throw e;
        }
        RecipeForm recipeForm = mapRecipeForm(recipeModel);
        model.put("recipeForm", recipeForm);
        model.put("recipeId", recipeId);
        session.setAttribute("recipeForm", recipeForm);
        return editRecipe;
    }

    @PostMapping("/recipe/edit/{id}")
    public String submitRecipe(@Valid @ModelAttribute("recipeForm") RecipeForm recipeForm, BindingResult bindingResult, ModelMap model, @PathVariable("id") Integer recipeId) {
        String view;
        if (bindingResult.hasErrors()) {
            model.put("recipeId", recipeId);
            view = editRecipe;
        } else {
            AppUtils.formatData(recipeForm);
            if (!recipeService.updateRecipe(recipeId, recipeForm)) {
                RecipeUpdateException e = new RecipeUpdateException();
                log.warn("Error while trying to edit a recipe with id: id: " + recipeId, e);
                throw e;
            }
            view = "redirect:" + AppUtils.buildRecipeUrl(recipeId, recipeForm.getRecipeName());
        }
        return view;
    }

    private RecipeForm mapRecipeForm(RecipeModel recipeModel) {
        RecipeForm recipeForm = new RecipeForm();
        if (recipeModel != null) {
            recipeForm.setRecipeName(recipeModel.getRecipeName());
            recipeForm.setImgUrl(recipeModel.getImgUrl());
            recipeForm.setIngredients(recipeModel.getIngredients());
            recipeForm.setDescription(recipeModel.getDescription());
            recipeForm.setPreparation(recipeModel.getPreparation());
        }
        return recipeForm;
    }

}