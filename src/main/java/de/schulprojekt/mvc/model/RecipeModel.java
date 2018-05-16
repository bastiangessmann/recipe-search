package de.schulprojekt.mvc.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Model object that represents a recipe data transfer object
 *
 * @author Bastian Gessmann
 */

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RecipeModel {

    private Integer id;

    private String recipeName;
    private String imgUrl;
    private String preparation;
    private String description;

    private List<IngredientModel> ingredients;
}
