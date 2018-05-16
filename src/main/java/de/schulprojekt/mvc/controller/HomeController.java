package de.schulprojekt.mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Handles requests at the root level of the application context
 *
 * @author Bastian Gessmann
 */
@Controller
public class HomeController {

    @GetMapping(value = {"/", "/*"})
    public String showHome() {
        return "redirect:/search";
    }
}
