package praktikum.test;

import io.restassured.response.Response;
import org.junit.jupiter.api.*;
import praktikum.base.BaseTest;
import praktikum.client.UserClient;
import praktikum.data.Login;

import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Авторизация пользователя")
public class LoginUserTest extends BaseTest {

    @BeforeEach
    public void setUp() {
        createUser();
    }

    @Test
    @DisplayName("Авторизация существующим пользователем")
    public void loginWithExistingUserTest() {

        Login login = new Login(user.getEmail(), user.getPassword());
        Response response = UserClient.login(login);

        response.then()
                .statusCode(200)
                .body("success", is(true))
                .body("user.email", equalTo(user.getEmail().toLowerCase()))
                .body("user.name", equalTo(user.getName()))
                .body("accessToken", notNullValue())
                .body("refreshToken", notNullValue());

        String newAccessToken = UserClient.getAccessToken(response);
        assertNotNull(newAccessToken, "Токен доступа не должен быть null");
    }

    @Test
    @DisplayName("Авторизация с неверным логином и паролем")
    public void loginWithWrongCredentialsTest() {

        Login login = new Login("wrong@email.com", "wrongpassword");
        Response response = UserClient.login(login);

        response.then()
                .statusCode(401)
                .body("success", is(false))
                .body("message", equalTo("email or password are incorrect"));
    }

    @AfterEach
    public void tearDown() {
        deleteUserIfExists();
    }
}