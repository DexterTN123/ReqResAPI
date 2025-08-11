package test.java.com.example.test;

import io.restassured.RestAssured;
import jdk.jfr.ContentType;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class GetUsersTest {
    @Test
    public void getUserResponse200(){
        RestAssured.baseURI ="https://reqres.in";
        String requestBody = "{ \"name\": \"Tendral\", \"job\": \"QA Engineer\" }";

        given().
                header("Content-Type", "application/json").log().all()
                .when()
                .post("/api/users")
                .then()
                .log().all()
                .statusCode(201)
                .body("name", equalTo("Tendral"));

    }
}
