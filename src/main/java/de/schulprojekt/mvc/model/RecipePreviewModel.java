package de.schulprojekt.mvc.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Model object that represents the preview of a recipe
 *
 * @author Bastian Gessmann
 */

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RecipePreviewModel {

    private Long recipeId;
    private String imgUrl;
    private String recipeName;
    private String recipeDescription;
}