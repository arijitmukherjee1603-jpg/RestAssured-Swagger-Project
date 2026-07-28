package api.test;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import api.endpoints.PetEndPoints;
import api.payload.Category;
import api.payload.Pet;
import api.payload.Tag;
import io.restassured.response.Response;

import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.github.javafaker.Faker;

public class PetTest {

	Pet petPayload;
	Faker faker;
	public Logger logger;

	// Start Setup
	@BeforeClass
	public void setUp() {
		petPayload = new Pet();
		faker = new Faker();
		logger = LogManager.getLogger(this.getClass());

		Category category = new Category();

		category.setId(1);
		category.setName("Dog");

		Tag tag = new Tag();

		tag.setId(1);
		tag.setName("Friendly");

		List<Tag> tagList = new ArrayList<>();
		tagList.add(tag);

		List<String> photoUrls = new ArrayList<>();

		photoUrls.add(faker.internet().url());

		petPayload.setId(faker.number().numberBetween(1000, 10000));
		petPayload.setCategory(category);
		petPayload.setName(faker.dog().name());
		petPayload.setPhotoUrls(photoUrls);
		petPayload.setTags(tagList);
		petPayload.setStatus("available");

	}
	// Setup Finished

	@Test(priority = 1)
	public void testCreatePet() {
		logger.info("Pet created successfully with ID: {}", petPayload.getId());

		Response response = PetEndPoints.createPet(petPayload);
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertEquals(response.jsonPath().getString("name"), petPayload.getName());
		Assert.assertEquals(response.jsonPath().getString("status"), petPayload.getStatus());
		Assert.assertEquals(response.jsonPath().getInt("id"), petPayload.getId());

		logger.info("Pet created successfully.");
	}

	@Test(dependsOnMethods = "testCreatePet")
	public void testGetPetById() {
		logger.info("Fetching Pet with ID: {}", petPayload.getId());

		Response response = PetEndPoints.getPetById((int) petPayload.getId());

		response.then().log().all();

		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertEquals(response.jsonPath().getInt("id"), petPayload.getId());
		Assert.assertEquals(response.jsonPath().getString("name"), petPayload.getName());
		Assert.assertEquals(response.jsonPath().getString("status"), petPayload.getStatus());

		logger.info("Pet fetched successfully.");
	}

	@Test(dependsOnMethods = "testGetPetById")
	public void testUpdatePet() {
		logger.info("Updating Pet with ID: {}", petPayload.getId());

		petPayload.setName(faker.dog().name()); // Explicitly changing the name for updating.
		petPayload.setStatus("sold"); // Explicitly changing the status for updating

		Response response = PetEndPoints.updatePet(petPayload);

		response.then().log().all();

		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertEquals(response.jsonPath().getInt("id"), petPayload.getId());
		Assert.assertEquals(response.jsonPath().getString("name"), petPayload.getName());
		Assert.assertEquals(response.jsonPath().getString("status"), petPayload.getStatus());

		logger.info("Pet updated successfully.");
	}

	@Test(dependsOnMethods = "testUpdatePet")
	public void testDeletePet() {
		logger.info("Deleting Pet with ID: {}", petPayload.getId());

		Response response = PetEndPoints.deletePet((int) petPayload.getId());

		response.then().log().all();

		Assert.assertEquals(response.getStatusCode(), 200);

		logger.info("Pet deleted successfully.");
	}

	// Calling GET method to verify that the PET is actually Deleted or Not.
	@Test(dependsOnMethods = "testDeletePet")
	public void testGetDeletedPet() {
		logger.info("Checking Deletion with ID {}", petPayload.getId());
		Response response = PetEndPoints.getPetById((int) petPayload.getId());

		response.then().log().all();

		Assert.assertEquals(response.getStatusCode(), 404);

		logger.info("Deletion verified successfully.");
	}

}
