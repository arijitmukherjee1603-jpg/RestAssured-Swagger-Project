package api.endpoints;

import static io.restassured.RestAssured.*;

import java.io.File;
import java.io.IOException;

import api.payload.Pet;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class PetEndPoints {

	public static Response createPet(Pet payload) {

		Response response = given().contentType(ContentType.JSON).accept(ContentType.JSON).body(payload).when()
				.post(Routes.postPetURL);

		return response;
	}

	public static Response updatePet(Pet payload) {

		Response response = given().contentType(ContentType.JSON).accept(ContentType.JSON).body(payload).when()
				.put(Routes.updatePetURL);

		return response;

	}

	public static Response getPetById(int petId) {
		Response response = given().contentType(ContentType.JSON).accept(ContentType.JSON).pathParam("petId", petId)
				.when().get(Routes.getPetURL);

		return response;
	}

	public static Response deletePet(int petId) {

		Response response = given().pathParam("petId", petId).contentType(ContentType.JSON).accept(ContentType.JSON)
				.when().delete(Routes.deletePetURL);

		return response;

	}

	public static Response findPetByStatus(String status) {

		Response response = given().contentType(ContentType.JSON).accept(ContentType.JSON).queryParam("status", status)
				.when().get(Routes.findPetByStatusURL);

		return response;
	}
	
	
	public static Response uploadImage(int petId , File file) throws IOException{
		
		Response response = given()
				.pathParam("petId", petId)
				.multiPart("file",file)
				.when().post(Routes.uploadPetImageURL);
		
		
		return response;
	}
	
	
	

}