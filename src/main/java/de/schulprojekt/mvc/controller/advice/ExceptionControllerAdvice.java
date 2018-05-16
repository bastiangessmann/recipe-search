package de.schulprojekt.mvc.controller.advice;

import de.schulprojekt.Exception.RecipeNotFoundException;
import de.schulprojekt.Exception.RecipeUpdateException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.sql.SQLException;

/**
 * Global exception handling
 * If an error is thrown this Controller will handle the Exception
 *
 * @author Bastian Gessmann
 */
@ControllerAdvice
public class ExceptionControllerAdvice {

    /**
     * Handles the given Exceptions sets the response status code 404 and renders a 'not found' view
     *
     * @return a 'not found' view
     */
    @ExceptionHandler(value = {Exception.class, RecipeNotFoundException.class})
    @ResponseStatus(value = HttpStatus.NOT_FOUND)
    public String handleNotFound() {
        return "404";
    }

    /**
     * Handles the given Exceptions sets the response status code 500 and renders an 'internal server error' view
     *
     * @return an 'internal server error' view
     */
    @ExceptionHandler(value = {RecipeUpdateException.class, SQLException.class})
    @ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR)
    public String handleInternalError() {
        return "500";
    }

}