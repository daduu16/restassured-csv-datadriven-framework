package services;

import base.BaseApi;
import io.restassured.response.Response;
import models.Product;

public class ProductService extends BaseApi {

    public Response createProduct(Product product) {
        return request()
                .body(product)
                .when()
                .post("/products");
    }
}
