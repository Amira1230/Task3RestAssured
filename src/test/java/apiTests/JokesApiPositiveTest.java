package apiTests;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class JokesApiPositiveTest {

    // Random joke
    @Test
    public void randomJokeWithDataTypeCheck() {
        given()
                .baseUri("https://official-joke-api.appspot.com")
                .when()
                .get("/random_joke")
                .then()
                .statusCode(200)
                .body("id", notNullValue())
                .body("id", instanceOf(Integer.class))
                .body("type", not(isEmptyString()))
                .body("type", instanceOf(String.class))
                .body("setup", not(isEmptyString()))
                .body("setup", instanceOf(String.class))
                .body("punchline", not(isEmptyString()))
                .body("punchline", instanceOf(String.class));
    }

    // Types of jokes
    @Test
    public void jokeTypes() {
        given()
                .baseUri("https://official-joke-api.appspot.com")
                .when()
                .get("/types")
                .then()
                .statusCode(200)
                .body("$", not(empty()));
    }

    // Ten random jokes
    @Test
    public void tenRandomJokes() {
        given()
                .baseUri("https://official-joke-api.appspot.com")
                .when()
                .get("/random_ten")
                .then()
                .statusCode(200)
                .body("size()", equalTo(10))
                .body("id", everyItem(notNullValue()))
                .body("type", everyItem(not(isEmptyString())))
                .body("setup", everyItem(not(isEmptyString())))
                .body("punchline", everyItem(not(isEmptyString())));
    }

    // Random joke by type
    @Test
    public void randomJokeByType() {
        given()
                .baseUri("https://official-joke-api.appspot.com")
                .when()
                .get("/jokes/programming/random")
                .then()
                .statusCode(200)
                .body("[0].type", equalTo("programming"))
                .body("[0].setup", not(isEmptyString()))
                .body("[0].punchline", not(isEmptyString()));
    }

    // Ten jokes by type
    @Test
    public void tenJokesByType() {
        given()
                .baseUri("https://official-joke-api.appspot.com")
                .when()
                .get("/jokes/programming/ten")
                .then()
                .statusCode(200)
                .body("size()", equalTo(10))
                .body("type", everyItem(equalTo("programming")))
                .body("setup", everyItem(not(isEmptyString())))
                .body("punchline", everyItem(not(isEmptyString())));
    }

    // Joke by ID
    @Test
    public void jokeById() {
        given()
                .baseUri("https://official-joke-api.appspot.com")
                .when()
                .get("/jokes/222")
                .then()
                .statusCode(200)
                .body("id", equalTo(222))
                .body("type", not(isEmptyString()))
                .body("setup", not(isEmptyString()))
                .body("punchline", not(isEmptyString()));
    }

    // Response time check
    @Test
    public void checkResponseTime() {
        given()
                .baseUri("https://official-joke-api.appspot.com")
                .when()
                .get("/random_joke")
                .then()
                .statusCode(200)
                .time(lessThan(2000L));
    }

    // Multiple requests return different jokes
    @Test
    public void randomJokeMultipleRequests() {
        int firstId =
                given()
                        .baseUri("https://official-joke-api.appspot.com")
                        .when()
                        .get("/random_joke")
                        .then()
                        .statusCode(200)
                        .extract().path("id");

        int secondId =
                given()
                        .baseUri("https://official-joke-api.appspot.com")
                        .when()
                        .get("/random_joke")
                        .then()
                        .statusCode(200)
                        .extract().path("id");

        assert firstId != secondId;
    }
}
