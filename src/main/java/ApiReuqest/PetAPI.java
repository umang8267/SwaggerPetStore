package ApiReuqest;

import static io.restassured.RestAssured.given;
import java.util.List;

import Pojo.Pet;
import io.restassured.response.Response;

public class PetAPI {

	// Add new Pet
	public Response addPet(int id, String name, String status, List<String> photoUrls) {
		Pet pet = new Pet();
		pet.setId(id);
		pet.setName(name);
		pet.setStatus(status);
		pet.setPhotoUrls(photoUrls);

		return given().header("Content-Type", "application/json").body(pet).when().post("/pet");
	}

	// Update Pet
	public Response updatePet(int id, String name, String status, List<String> photoUrls) {
		Pet pet = new Pet();
		pet.setId(id);
		pet.setName(name);
		pet.setStatus(status);
		pet.setPhotoUrls(photoUrls);

		return given().header("Content-Type", "application/json").body(pet).when().put("/pet");
	}

	// Delete Pet
	public Response deletePet(int id) {
		return given().header("Content-Type", "application/json").when().delete("/pet/" + id);
	}

	// Get Pets by Status
	public Response getPetsByStatus(String status) {
		return given().queryParam("status", status).header("Content-Type", "application/json").when()
				.get("/pet/findByStatus");
	}



	public Response validatePetSchema(String status) {
		return given().queryParam("status", status).header("Content-Type", "application/json").when()
				.get("/pet/findByStatus");
//            	.then()
//                .statusCode(200) // Check status code
//                .assertThat()
//                .body(matchesJsonSchemaInClasspath("schemas/PetSchema.json"));
	}

}
