import io.restassured.RestAssured;
import io.restassured.http.ContentType;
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
       given()
       .when()
           .get("/users/2")
       .then()
           .statusCode(200)
           .time(lessThan(3000L))
           .body("name", equalTo("Ervin Howell"));
    }

    @Test
    public void testPostCreateUser(){
        String requestBody = "{\n" + " \"name\" : \"Eren\", \n" +
                             " \"job\" : \"Software Engineer\"\n" +
                             "}";
        given()
                .contentType(ContentType.JSON)
                .body(requestBody)
            .when()
                .post("/users")
            .then()
                .statusCode(201)
                .log().all()
                .time(lessThan(2000L))
                .body("name", equalTo("Eren"));

        System.out.println("POST testi başarıyla tamamlandı");
    }
}
