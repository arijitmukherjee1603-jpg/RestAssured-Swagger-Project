package api.test;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndPoints;
import api.payload.User;
import io.restassured.response.Response;

public class UserTest {

	// Used to generate random test data
	private Faker faker;

	// Stores the user data that will be sent in API requests
	private User userPayload;
	public Logger logger;
	@BeforeClass
	public void setup() {

		// Initialize Faker and User object only once
		faker = new Faker();
		userPayload = new User();
		

		// Generate random user details
		userPayload.setId(faker.idNumber().hashCode());
		userPayload.setUsername(faker.name().username());
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		userPayload.setPassword(faker.internet().password(5, 10));
		userPayload.setPhone(faker.phoneNumber().cellPhone());

		// userPayload.setUserStatus(faker.bool().bool());
		logger = LogManager.getLogger(this.getClass());
		
	}


	@Test(priority = 1)
	public void testPostUser() {

	    logger.info("********** Creating User **********");

	    Response response = UserEndPoints.createUser(userPayload);

	    response.then().log().all();

	    Assert.assertEquals(response.getStatusCode(), 200);

	    logger.info("********** User Created Successfully **********");
	}

	@Test(priority = 2)
	public void testGetUser() {

	    logger.info("********** Getting User Details **********");

	    Response response = UserEndPoints.getUser(userPayload.getUsername());

	    response.then().log().all();

	    Assert.assertEquals(response.getStatusCode(), 200);

	    logger.info("********** User Retrieved Successfully **********");
	}
	
	@Test(priority = 3)
	public void testUpdateUser() {

	    logger.info("********** Updating User **********");

	    userPayload.setFirstName(faker.name().firstName());
	    userPayload.setLastName(faker.name().lastName());

	    Response response = UserEndPoints.updateUser(userPayload.getUsername(), userPayload);

	    response.then().log().all();

	    Assert.assertEquals(response.getStatusCode(), 200);

	    logger.info("********** User Updated Successfully **********");
	}

	@Test(priority = 4)
	public void testDeleteUser() {

	    logger.info("********** Deleting User **********");

	    Response response = UserEndPoints.deleteUser(userPayload.getUsername());

	    response.then().log().all();

	    Assert.assertEquals(response.getStatusCode(), 200);

	    logger.info("********** User Deleted Successfully **********");
	}
}