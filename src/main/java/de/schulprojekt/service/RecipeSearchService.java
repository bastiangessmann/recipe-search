package de.schulprojekt.service;

import de.schulprojekt.mvc.model.RecipePreviewModel;

import java.util.List;

/**
 * Interface that is used to search recipes
 * Will communicate with the persistence layer
 *
 * @author Bastian Gessmann
 * @see de.schulprojekt.dao.RecipeDao
 */
public interface RecipeSearchService {

    /**
     * Performs a search with the given searchTerm and returns the result mapped to a list of {@code RecipePreviewModel} objects. If no results were found an empty list will be returned.
     *
     * @param commaSeparatedSearchTerm a comma separated {@code String} is used to perform the query
     * @return the search result mapped to a list of {@code RecipePreviewModel} objects. If no results were found an empty list will be returned.
     * @see de.schulprojekt.dao.RecipeDao#ingredientSearch(List)
     */
    List<RecipePreviewModel> ingredientSearch(String commaSeparatedSearchTerm);
}
