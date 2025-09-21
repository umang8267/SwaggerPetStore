package tests;


import java.io.InputStream;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import ApiReuqest.PetAPI;
import BaseFile.Base;
//import base.BaseTest;
//import pages.PetAPI;
import Utils.ConfigReader;
import io.restassured.response.Response;
import static io.restassured.module.jsv.JsonSchemaValidator.*;


public class PetTests extends Base {
    private static int petId;
    PetAPI petAPI = new PetAPI();

    @Test(priority = 1)
    public void testAddNewPet() {
        Response res = petAPI.addPet(232122,
                ConfigReader.get("pet.default.name"),
                ConfigReader.get("pet.default.status"),
                List.of(ConfigReader.get("pet.default.photo"))
        );

        res.prettyPrint();
        petId = res.jsonPath().getInt("id");
        Assert.assertEquals(res.getStatusCode(), 200, "Pet creation failed");
    }

    @Test(priority = 2)
    public void testUpdatePet() {
        Response res = petAPI.updatePet(petId,"Tommy","sold",List.of(ConfigReader.get("pet.default.photo")));

        res.prettyPrint();
        Assert.assertEquals(res.getStatusCode(), 200, "Pet update failed");
    }

//    @Test(priority = 5)
//    public void testGetPetsByStatus() {
//        Response res = petAPI.getPetsByStatus("available");
//        res.prettyPrint();
//        Assert.assertEquals(res.getStatusCode(), 200, "Get pets by status failed");
//    }

    @Test(priority = 3)
    public void testDeletePet() {
        Response res = petAPI.deletePet(petId);
        res.prettyPrint();
        Assert.assertEquals(res.getStatusCode(), 200, "Pet deletion failed");
    }
    
    
    @Test(priority = 4)
    public void validateSchemaOfJsonOfAllPets() {
        // Call API and get response
        Response res = petAPI.validatePetSchema("available");
        res.prettyPrint();

        // Assert status code
        Assert.assertEquals(res.getStatusCode(), 200, "Get pets by status failed");

        res.then().assertThat()
        .body(matchesJsonSchemaInClasspath("Scemas/pet-scema.json"));
    }
    
}
