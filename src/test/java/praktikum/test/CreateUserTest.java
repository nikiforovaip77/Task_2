package praktikum.test;

import io.restassured.response.Response;
import org.junit.jupiter.api.*;
import praktikum.base.BaseTest;
import praktikum.client.UserClient;
import praktikum.data.User;
import praktikum.data.UserTestData;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Создание пользователя")
public class CreateUserTest extends BaseTest {

    @BeforeEach
    public void setUp() {
        user = UserTestData.getRandomUser();
    }

    @Test
    @DisplayName("Создание уникального пользователя")
    public void createUniqueUserTest() {

        Response response = UserClient.register(user);

        response.then()
                .statusCode(200)
                .body("success", is(true))
                .body("user.email", equalTo(user.getEmail().toLowerCase()))
                .body("user.name", equalTo(user.getName()))
                .body("accessToken", notNullValue())
                .body("refreshToken", notNullValue());

        accessToken = UserClient.getAccessToken(response);
        assertNotNull(accessToken, "Токен доступа не должен быть null");
    }

    @Test
    @DisplayName("Создание существующего пользователя")
    public void createExistingUserTest() {
        // Создаем первого пользователя
        Response firstResponse = UserClient.register(user);
        accessToken = UserClient.getAccessToken(firstResponse);

        // Пытаемся создать пользователя с теми же данными
        Response secondResponse = UserClient.register(user);

        secondResponse.then()
                .statusCode(403)
                .body("success", is(false))
                .body("message", equalTo("User already exists"));
    }

    @Test
    @DisplayName("Создание пользователя без обязательного поля (email)")
    public void createUserWithoutEmailTest() {

        User userWithoutEmail = UserTestData.getUserWithoutEmail();

        Response response = UserClient.register(userWithoutEmail);

        response.then()
                .statusCode(403)
                .body("success", is(false))
                .body("message", equalTo("Email, password and name are required fields"));
    }

    @Test
    @DisplayName("Создание пользователя без обязательного поля (password)")
    public void createUserWithoutPasswordTest() {

        User userWithoutPassword = UserTestData.getUserWithoutPassword();

        Response response = UserClient.register(userWithoutPassword);

        response.then()
                .statusCode(403)
                .body("success", is(false))
                .body("message", equalTo("Email, password and name are required fields"));
    }

    @Test
    @DisplayName("Создание пользователя без обязательного поля (name)")
    public void createUserWithoutNameTest() {

        User userWithoutName = UserTestData.getUserWithoutName();

        Response response = UserClient.register(userWithoutName);

        response.then()
                .statusCode(403)
                .body("success", is(false))
                .body("message", equalTo("Email, password and name are required fields"));
    }

    @AfterEach
    public void tearDown() {
        deleteUserIfExists();
    }

}