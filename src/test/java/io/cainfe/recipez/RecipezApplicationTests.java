package io.cainfe.recipez;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.client.RestTestClient;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
class RecipezApplicationTests {

	@Autowired 
	RestTestClient restClient;

	@Test 
	void shouldReturnARecipeWhenDataIsSaved() {
		restClient.get().uri("/recipe/99")
			.accept(MediaType.APPLICATION_JSON)
			.exchange()
			.expectStatus().isOk()
			.expectBody(Recipe.class)
			.consumeWith(result -> {
				Recipe recipe = result.getResponseBody();
				assertThat(recipe.id()).isEqualTo(99);
				assertThat(recipe.title()).isEqualTo("Chicken Adobo");
			});
	}

	@Test 
	void shouldNotReturnARecipeWithAnUnknownId() {
		restClient.get().uri("/recipe/1000")
			.accept(MediaType.APPLICATION_JSON)
			.exchange()
			.expectStatus().isNotFound()
			.expectBody().isEmpty();
	}

}
