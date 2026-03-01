package praktikum.client;

import io.restassured.response.Response;
import praktikum.api.UserAuthApi;
import praktikum.data.Login;
import praktikum.data.User;

public class UserClient {

    public static Response register(User user) {
        return UserAuthApi.registerUser(user);
    }

    public static Response login(Login login) {
        return UserAuthApi.loginUser(login);
    }

    public static Response delete(String accessToken) {
        return UserAuthApi.deleteUser(accessToken);
    }

    public static String getAccessToken(Response response) {
        return UserAuthApi.getAccessToken(response);
    }
}