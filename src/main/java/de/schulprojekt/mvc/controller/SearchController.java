package de.schulprojekt.mvc.controller;

import de.schulprojekt.mvc.model.RecipePreviewModel;
import de.schulprojekt.mvc.model.SearchForm;
import de.schulprojekt.service.RecipeSearchService;
import de.schulprojekt.utils.AppUtils;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.SessionAttributes;

import javax.validation.Valid;
import java.util.List;
import java.util.Locale;

/**
 * Handles requests for search queries
 *
 * @author Bastian Gessmann
 */
@Controller
@SessionAttributes("searchForm")
@Log4j2
public class SearchController {

    private final RecipeSearchService recipeSearchService;
    private final String searchView = "search";

    @Autowired
    public SearchController(RecipeSearchService recipeSearchService) {
        this.recipeSearchService = recipeSearchService;
    }

    @ModelAttribute("searchForm")
    public SearchForm initSearchForm() {
        return new SearchForm();
    }

    @GetMapping("/search")
    public String showSearch(ModelMap model) {
        model.put("searchForm", new SearchForm());
        return searchView;
    }

    @PostMapping(value = {"/search", "/searchresult"})
    public String submitSearch(@Valid @ModelAttribute("searchForm") SearchForm searchForm, BindingResult bindingResult) {
        String view;
        if (bindingResult.hasErrors()) {
            view = searchView;
        } else {
            view = "redirect:/searchresult";
        }
        return view;
    }

    @GetMapping("/searchresult")
    public String showSearchResult(ModelMap model, @Valid @ModelAttribute("searchForm") SearchForm searchForm, BindingResult bindingResult, Locale locale) {
        String view;
        if (bindingResult.hasErrors()) {
            view = "redirect:/search";
        } else {
            long start = System.currentTimeMillis();
            List<RecipePreviewModel> recipes = recipeSearchService.ingredientSearch(searchForm.getSearchTerm());
            model.put("timeElapsed", AppUtils.getTimeInSecsAsString(start, locale));
            model.put("recipePreviews", recipes);
            view = "searchresult";
        }
        return view;
    }
}
