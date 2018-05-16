package de.schulprojekt.mvc.controller.advice;

import org.springframework.beans.propertyeditors.StringTrimmerEditor;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.InitBinder;

/**
 * Global configuration for data binding from web request parameters
 *
 * @author Bastian Gessmann
 */
@ControllerAdvice
public class GlobalBindingInitializer {

    /**
     * Registers a property editor to the given binder to trim {@code Strings} in form objects
     *
     * @param binder used to register the property editor
     */
    @InitBinder
    public void registerStringTrimmer(WebDataBinder binder) {
        binder.registerCustomEditor(String.class, new StringTrimmerEditor(true));
    }

}
