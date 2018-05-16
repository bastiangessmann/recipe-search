package de.schulprojekt.service;

import de.schulprojekt.dao.RecipeDao;
import de.schulprojekt.mvc.model.RecipePreviewModel;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * A MySql implementation of {@link RecipeSearchService}
 *
 * @author Bastian Gessmann
 */
@Service
public class RecipeSearchServiceMysqlImpl implements RecipeSearchService {

    private final RecipeDao recipeDao;

    @Autowired
    public RecipeSearchServiceMysqlImpl(RecipeDao recipeDao) {
        this.recipeDao = recipeDao;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<RecipePreviewModel> ingredientSearch(String commaSeparatedSearchTerm) {
        List<RecipePreviewModel> searchResult = new ArrayList<>();

        if (StringUtils.isNotBlank(commaSeparatedSearchTerm)) {
            List<String> ingredients = mapQueryItemsToList(commaSeparatedSearchTerm);
            List<Integer> recipeIds = new ArrayList<>(recipeDao.ingredientSearch(ingredients));

            if (CollectionUtils.isNotEmpty(recipeIds)) {
                searchResult.addAll(recipeDao.getRecipePreviewsForIds(recipeIds));
            }
        }

        return searchResult;
    }

    private List<String> mapQueryItemsToList(String commaSeparatedSearchTerm) {
        return Arrays.asList(commaSeparatedSearchTerm.split("\\s*,\\s*"));
    }
}
