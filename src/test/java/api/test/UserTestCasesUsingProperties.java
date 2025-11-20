package api.test;

import api.endpoints.userEndPoints;
import api.payloads.User;
import com.github.javafaker.Faker;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import api.endpoints.userEndPointsUsingProperties;

public class UserTestCasesUsingProperties {

    Faker faker;
    User userPayload;

    public Logger logger;

    @BeforeClass
    public void setUp() {
        faker = new Faker();
        userPayload = new User();

        userPayload.setId(faker.idNumber().hashCode());
        userPayload.setUsername(faker.name().username());
        userPayload.setFirstName(faker.name().firstName());
        userPayload.setLastName(faker.name().lastName());
        userPayload.setEmail(faker.internet().safeEmailAddress());
        userPayload.setPassword(faker.internet().password());
        userPayload.setPhone(faker.phoneNumber().cellPhone());

        //logs
        logger = LogManager.getLogger(this.getClass());
    }

    @Test(priority = 1)
    public void testPostUser() {
        logger.info("********* Creating User **********");
        Response response = userEndPointsUsingProperties.createUser(userPayload);
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(),200);
        logger.info("********* Created User **********");

    }

    @Test(priority = 2)
    public void testGetUser() {
        logger.info("********* Getting User **********");

        Response response = userEndPointsUsingProperties.readUser(this.userPayload.getUsername());
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(),200);

        logger.info("********* User got **********");

    }

    @Test(priority = 3)
    public void testUpdateUser() {

        logger.info("********* Updating User **********");


        userPayload.setFirstName(faker.name().firstName());
        userPayload.setLastName(faker.name().lastName());
        userPayload.setEmail(faker.internet().safeEmailAddress());

        Response response = userEndPointsUsingProperties.updateUser(this.userPayload.getUsername(),this.userPayload);
        response.then().log().body();
        Assert.assertEquals(response.getStatusCode(),200);

        //Checking data after data
        Response responseAfterUpdate = userEndPointsUsingProperties.readUser(this.userPayload.getUsername());
        response.then().log().all();
        logger.info("*********  User Updated **********");

    }

    @Test(priority = 4)
    public void testDeleteUser() {
        logger.info("********* Deleting User **********");


        Response response = userEndPointsUsingProperties.deleteUser(this.userPayload.getUsername());
        Assert.assertEquals(response.getStatusCode(),200);

        logger.info("********* Deleted User **********");

    }
}
