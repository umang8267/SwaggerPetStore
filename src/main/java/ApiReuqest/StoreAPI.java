package ApiReuqest;

import static io.restassured.RestAssured.given;
import Pojo.Store;
import io.restassured.response.Response;

public class StoreAPI {

    // Create Store Order
    public Response createOrder(Store storeData) {
        return given()
                .header("Content-Type", "application/json")
                .body(storeData)
                .when()
                .post("/store/order");
    }

    // Get All Inventory
    public Response getInventory() {
        return given()
                .header("Content-Type", "application/json")
                .when()
                .get("/store/inventory");
    }

    // Get Specific Store by ID
    public Response getOrderById(String id) {
        return given()
                .header("Content-Type", "application/json")
                .when()
                .get("/store/order/" + id);
    }

    // Delete Store by ID
    public Response deleteOrderById(String id) {
        return given()
                .header("Content-Type", "application/json")
                .when()
                .delete("/store/order/" + id);
    }
}
