package requestBuilder;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static commons.Routes.BASE_URL;

public class AdminRequestBuilder {

    public static String adminToken;
    public static String adminUsername = "ngwanak@gmail.com";
    public static String adminPassword = "Mets@cool";

    public static Response adminLogin(){

        Response response = UserRequestBuilder.userLogin(adminUsername, adminPassword);
        adminToken = response.jsonPath().getString("data.token");

        System.out.println("Admin Token: " + adminToken);

        return response;
    }

    public static Response userApproval() {

        String apiPath = "/APIDEV/admin/users/"
                + UserRequestBuilder.registeredUserId
                + "/approve";

        return RestAssured.given()
                .baseUri(BASE_URL)
                .basePath(apiPath)
                .contentType("application/json")
                .header("Authorization", "Bearer " + adminToken)
                .log().all()
                .when()
                .put()
                .then()
                .extract()
                .response();
    }
}