package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import ApiReuqest.StoreAPI;
import BaseFile.Base;
import Pojo.Store;
import Utils.ConfigReader;
import io.restassured.response.Response;

public class StoreTests extends Base {
    private static String orderId;
    StoreAPI storeAPI = new StoreAPI();

    @Test(priority = 1)
    public void testCreateOrder() {
        Store store = new Store();
        store.setId(ConfigReader.get("store.default.id"));
        store.setPetId(ConfigReader.get("store.default.petId"));
        store.setQuantity(ConfigReader.get("store.default.quantity"));
        store.setShipDate(ConfigReader.get("store.default.shipDate"));
        store.setStatus(ConfigReader.get("store.default.status"));
        store.setComplete(ConfigReader.get("store.default.complete"));

        Response res = storeAPI.createOrder(store);
        res.prettyPrint();

        orderId = res.jsonPath().getString("id");
        Assert.assertEquals(res.getStatusCode(), 200, "Order creation failed");
    }

    @Test(priority = 2)
    public void testGetInventory() {
        Response res = storeAPI.getInventory();
        res.prettyPrint();
        Assert.assertEquals(res.getStatusCode(), 200, "Get inventory failed");
    }

    @Test(priority = 3)
    public void testGetOrderById() {
        Response res = storeAPI.getOrderById(orderId);
        res.prettyPrint();
        Assert.assertEquals(res.jsonPath().getString("status"), "placed", "Order status mismatch");
    }

    @Test(priority = 4)
    public void testDeleteOrder() {
        Response res = storeAPI.deleteOrderById(orderId);
        res.prettyPrint();
        Assert.assertEquals(res.getStatusCode(), 200, "Order deletion failed");
    }
}
