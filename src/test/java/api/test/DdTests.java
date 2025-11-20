package api.test;

import api.payloads.User;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import api.endpoints.userEndPoints;
import api.utilities.DataProviders;  // <-- IMPORTANT

public class DdTests {

    @Test(priority = 1, dataProvider = "Data", dataProviderClass = DataProviders.class)
    public void testPostUser(String userId, String userName, String fName, String lName, String email, String pwd , String phone) {
        User userPayload = new User();

        userPayload.setId(Integer.parseInt(userId));
        userPayload.setUsername(userName);
        userPayload.setFirstName(fName);
        userPayload.setLastName(lName);
        userPayload.setEmail(email);
        userPayload.setPassword(pwd);
        userPayload.setPhone(phone);

        Response response = userEndPoints.createUser(userPayload);
        Assert.assertEquals(response.getStatusCode(),200);
    }

    @Test(priority = 2, dataProvider = "UserNames", dataProviderClass = DataProviders.class)
    public void testDeleteByName(String userName) {
        Response response = userEndPoints.deleteUser(userName);
        Assert.assertEquals(response.getStatusCode(),200);
    }
}
