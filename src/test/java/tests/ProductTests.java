package tests;

import models.Product;
import org.testng.annotations.Test;
import services.ProductService;
import utils.CSVUtils;

import static org.hamcrest.Matchers.equalTo;

public class ProductTests {

    ProductService productService = new ProductService();

    @Test(dataProvider = "productData", dataProviderClass = CSVUtils.class)
    public void testCreateProduct(String name, String category, String price,
                                  String stock, String expectedStatus) {

        Product product = new Product(
                name.isEmpty() ? null : name,
                category.isEmpty() ? null : category,
                price.isEmpty() ? null : Double.parseDouble(price),
                stock.isEmpty() ? null : Integer.parseInt(stock)
        );

        productService.createProduct(product)
                .then()
                .statusCode(Integer.parseInt(expectedStatus));
    }
}
