package de.schulprojekt.mvc.controller;

import de.schulprojekt.service.RecipeService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Handles requests to modify data in the current data source
 *
 * @author Bastian Gessmann
 */
@RestController
public class DataController {

    private final RecipeService mysqlRecipeService;

    @Autowired
    public DataController(RecipeService mysqlRecipeService) {
        this.mysqlRecipeService = mysqlRecipeService;
    }

    @GetMapping("/mysql/delete")
    public ResponseEntity<String> deleteMysqlDb() {
        boolean success = mysqlRecipeService.deleteAllData();
        if (!success) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while deleting data");
        }

        return ResponseEntity.ok("Data deleted successfully");
    }

}

