package de.schulprojekt.mvc.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.util.List;

/**
 * Form object class that represents a recipe form to transfer data from the frontend into the backend
 *
 * @author Bastian Gessmann
 */

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RecipeForm {

    @NotBlank
    @Size(min = 1, max = 200)
    private String recipeName;

    @Size(max = 500)
    private String imgUrl;

    @NotBlank
    @Size(min = 1, max = 5000)
    private String preparation;

    @Size(max = 2000)
    private String description;

    @Valid
    private List<IngredientModel> ingredients;
}