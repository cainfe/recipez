package io.cainfe.recipez;

import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController 
@RequestMapping("/recipe")
public class RecipeController {
    private final RecipeRepository recipeRepository;

    private RecipeController(RecipeRepository recipeRepository) {
        this.recipeRepository = recipeRepository;
    }

    @GetMapping("/{requestedId}")    
    private ResponseEntity<Recipe> findById(@PathVariable Long requestedId) {
        Optional<Recipe> recipeOptional = recipeRepository.findById(requestedId);

        if (recipeOptional.isPresent()) {
            return ResponseEntity.ok(recipeOptional.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
