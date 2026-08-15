package test;

import com.github.javafaker.Faker;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import requestBuilder.AdminRequestBuilder;
import requestBuilder.UserRequestBuilder;

public class UserTests {

    static String firstName;
    static String lastName;
    static String email;
    static String password;
    static String groupId;

    static Faker faker = new Faker();

    public static void setupData() {
        firstName = faker.name().firstName();
        lastName = faker.name().lastName();
        email = "Group4" + faker.internet().emailAddress(); // unique email for each test run
        password = "Pass@1234";
        groupId = "5328c91e-fc40-11f0-8e00-5000e6331276";
    }
    @Test
    public void testUserRegistration() {
        // Implement the test logic for user registration
        Response response = UserRequestBuilder.userRegistrationRequest(firstName, lastName, email, password, groupId);

        Assert.assertEquals(201, response.getStatusCode());
    }

    @Test(dependsOnMethods = "testUserRegistration")
    public void adminLogin() {
        // Implement the test logic for admin login
        Response response = AdminRequestBuilder.adminLogin("AdminRequestBuilder.adminusername", "AdminRequestBuilder.adminPassword");
        response.then().log().all();

        Assert.assertEquals(200, response.getStatusCode());

    }

    @Test(dependsOnMethods = "adminLogin")
    public void testUserApproval() {
        // Implement the test logic for user approval
        Response response = AdminRequestBuilder.UserApproval();
        response.then().log().all();

        Assert.assertEquals(200, response.getStatusCode());
    }
}

