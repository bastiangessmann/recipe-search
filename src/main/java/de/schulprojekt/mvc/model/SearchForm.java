package de.schulprojekt.mvc.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;

/**
 * Form object that represents a search form to transfer data from the frontend into the backend
 *
 * @author Bastian Gessmann
 */

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SearchForm {

    @NotBlank
    private String searchTerm;
}
