package base;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

public class BaseApi {

    protected RequestSpecification request() {
        return RestAssured
                .given()
                .baseUri("https://api.mystore.com/v1")
                .contentType("application/json");
    }
}
