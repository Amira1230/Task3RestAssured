package apiTests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class JokesApiNegativeTest {

    //  Test for invalid base URI (host not found)
    @Test
    public void invalidBaseURI() {
        try {
            Response response = RestAssured
                    .given()
                    .baseUri("https://official-joke-api.wrong")
                    .when()
                    .get("/random_joke");
            Assert.fail("Expected connection failure, but got status: " + response.getStatusCode());
        } catch (Exception e) {
            System.out.println("✅ Invalid base URI test passed.");
        }
    }

    //  Test for valid endpoint but wrong path (404 Not Found)
    @Test
    public void testNotFoundEndpoint() {
        given()
                .baseUri("https://official-joke-api.appspot.com")
                .when()
                .get("/random_joke_wrong")
                .then()
                .statusCode(404);
    }

    //  Test for invalid joke ID (non-existent ID)
    @Test
    public void jokeWithInvalidId() {
        given()
                .baseUri("https://official-joke-api.appspot.com")
                .when()
                .get("/jokes/999999")
                .then()
                .statusCode(404);
    }

    // Test for empty joke type
    @Test
    public void jokeWithEmptyType() {
        given()
                .baseUri("https://official-joke-api.appspot.com")
                .when()
                .get("/jokes//random") // نوع فارغ
                .then()
                .statusCode(404); // أو 200 حسب سلوك الـ API
    }

    // Test for XSS attempt in joke type
    @Test
    public void jokeWithTypeXSS() {
        given()
                .baseUri("https://official-joke-api.appspot.com")
                .when()
                .get("/jokes/<script>alert('xss')</script>/random")
                .then()
                .statusCode(404); // أو 200 لو الـ API بيتجاهله
    }

    //  Test for LARGE NUM OF ID
    @Test
    public void jokeWithHugeId() {
        given()
                .baseUri("https://official-joke-api.appspot.com")
                .when()
                .get("/jokes/999999999999999999999999999")
                .then()
                .statusCode(404);
    }

    //  Test BY USING POST METHOD
    @Test
    public void postOnGetEndpoint() {
        given()
                .baseUri("https://official-joke-api.appspot.com")
                .when()
                .post("/random_joke")
                .then()
                .statusCode(404); // Express.js returns 404
    }
    //TEST CASE SENSETIVE
    @Test
    public void jokeTypeUpperCase() {
        given()
                .baseUri("https://official-joke-api.appspot.com")
                .when()
                .get("/jokes/PROGRAMMING/random")
                .then()
                .statusCode(200);
    }
}