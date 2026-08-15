package payloadBuilder;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

public class UserPayload {

    public static JSONObject userRegistrationPayload(String firstName, String lastName, String email, String password, String groupId) {
        JSONObject registerUser = new JSONObject();
        registerUser.put("firstName", firstName);
        registerUser.put("lastName", lastName);
        registerUser.put("email", email);
        registerUser.put("password", password);
        registerUser.put("confirmPassword", password);
        registerUser.put("groupId", groupId);

        return registerUser;
    }
    @Test
    public static JSONObject loginPayload(String email, String password) {
        JSONObject loginUser = new JSONObject();
        loginUser.put("email", email);
        loginUser.put("password", password);

        return loginUser;
    }
}