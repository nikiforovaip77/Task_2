package praktikum.base;

import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;
import praktikum.config.Config;
import praktikum.client.UserClient;
import praktikum.data.User;
import praktikum.data.UserTestData;
import io.restassured.response.Response;

public abstract class BaseTest {

    protected User user;
    protected String accessToken;

    @BeforeAll
    static void globalSetUp() {

        RestAssured.baseURI = Config.BASE_URL;
    }

    protected void createUser() {
        user = UserTestData.getRandomUser();
        Response response = UserClient.register(user);
        accessToken = UserClient.getAccessToken(response);
    }

    protected void deleteUserIfExists() {
        if (accessToken != null) {
            UserClient.delete(accessToken);
        }
    }
}