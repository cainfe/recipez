package io.cainfe.recipez;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.JsonTest;
import org.springframework.boot.test.json.JacksonTester;

import java.io.IOException;

import static org.assertj.core.api.Assertions.assertThat;

@JsonTest
public class RecipeJsonTest {

    @Autowired 
    private JacksonTester<Recipe> json;
    
    @Test 
    void recipeSerializationTest() throws IOException {
        Recipe recipe = new Recipe(99L, "Chicken Adobo");

        assertThat(json.write(recipe)).isStrictlyEqualToJson("expected.json");
        assertThat(json.write(recipe)).hasJsonPathNumberValue("@.id");
        assertThat(json.write(recipe)).extractingJsonPathNumberValue("@.id").isEqualTo(99);
        assertThat(json.write(recipe)).hasJsonPathStringValue("@.title");
        assertThat(json.write(recipe)).extractingJsonPathStringValue("@.title").isEqualTo("Chicken Adobo");
    }

    @Test 
    void recipeDeserializationTest() throws IOException {
        String expected = """
            {
                "id":99,
                "title":"Chicken Adobo"
            }
            """;
        
        assertThat(json.parse(expected)).isEqualTo(new Recipe(99L, "Chicken Adobo"));
        assertThat(json.parseObject(expected).id()).isEqualTo(99);
        assertThat(json.parseObject(expected).title()).isEqualTo("Chicken Adobo");
    }
}
