package de.schulprojekt.mvc.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

/**
 * Model object class that represents an ingredient
 *
 * @author Bastian Gessmann
 */

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class IngredientModel {

    private Integer id;

    @NotBlank
    @Size(min = 1, max = 50)
    private String amount;

    @NotBlank
    @Size(min = 1, max = 250)
    private String ingredient;
}