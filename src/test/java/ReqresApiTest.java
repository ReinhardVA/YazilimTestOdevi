import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ReqresApiTest {

    @BeforeAll
    public static void setup(){
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    @Test
    public void testGetSingleUser(){
       Response response = given()
       .when()
           .get("/users/2")
       .then()
           .statusCode(200)
           .time(lessThan(3000L))
           .body("name", equalTo("Ervin Howell"))
       .extract()
           .response();

       long responseTime = response.getTime();
       long responseCode = response.statusCode();
       String responseName = response.jsonPath().getString("name");
       System.out.println("Response Time: " + responseTime);
       System.out.println("Response Code: " + responseCode);
       System.out.println("Response Name: " + responseName);

    }

    @Test
    public void testPostCreateUser(){
        String requestBody = "{\n" + " \"name\" : \"Eren\", \n" +
                             " \"job\" : \"Software Engineer\"\n" +
                             "}";
       Response response = given()
                .contentType(ContentType.JSON)
                .body(requestBody)
            .when()
                .post("/users")
            .then()
                .statusCode(201)
                .time(lessThan(2000L))
                .body("name", equalTo("Eren"))
                .extract()
                .response();

        long responseTime = response.getTime();
        long responseCode = response.statusCode();
        String responseName = response.jsonPath().getString("name");
        String responseID= response.jsonPath().getString("id");

        System.out.println("Response Time: " + responseTime);
        System.out.println("Response Code: " + responseCode);
        System.out.println("Response ID: " + responseID);
        System.out.println("Response Name: " + responseName);

    }
}
