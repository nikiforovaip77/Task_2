package praktikum.test;

import io.restassured.response.Response;
import org.apache.commons.lang3.RandomStringUtils;
import org.junit.jupiter.api.*;
import praktikum.api.UserApi;
import praktikum.base.BaseTest;
import praktikum.data.User;

import static org.hamcrest.Matchers.*;

@DisplayName("Изменение данных пользователя")
public class UpdateUserTest extends BaseTest {

    @BeforeEach
    public void setUp() {
        createUser();
    }

    @Test
    @DisplayName("Изменение email пользователя с авторизацией")
    public void updateEmailWithAuthTest() {
        String newEmail = RandomStringUtils.randomAlphabetic(8) + "@new.com";
        User updatedUser = new User(newEmail, user.getPassword(), user.getName());

        Response response = UserApi.updateUserWithAuth(updatedUser, accessToken);

        response.then()
                .statusCode(200)
                .body("success", is(true))
                .body("user.email", equalTo(newEmail.toLowerCase()))
                .body("user.name", equalTo(user.getName()));
    }

    @Test
    @DisplayName("Изменение имени пользователя с авторизацией")
    public void updateNameWithAuthTest() {
        String newName = RandomStringUtils.randomAlphabetic(8);
        User updatedUser = new User(user.getEmail(), user.getPassword(), newName);

        Response response = UserApi.updateUserWithAuth(updatedUser, accessToken);

        response.then()
                .statusCode(200)
                .body("success", is(true))
                .body("user.email", equalTo(user.getEmail().toLowerCase()))
                .body("user.name", equalTo(newName));
    }

    @Test
    @DisplayName("Изменение пароля пользователя с авторизацией")
    public void updatePasswordWithAuthTest() {
        String newPassword = RandomStringUtils.randomAlphabetic(8);
        User updatedUser = new User(user.getEmail(), newPassword, user.getName());

        Response response = UserApi.updateUserWithAuth(updatedUser, accessToken);

        response.then()
                .statusCode(200)
                .body("success", is(true))
                .body("user.email", equalTo(user.getEmail().toLowerCase()))
                .body("user.name", equalTo(user.getName()));
    }

    @Test
    @DisplayName("Изменение всех полей пользователя с авторизацией")
    public void updateAllFieldsWithAuthTest() {
        String newEmail = RandomStringUtils.randomAlphabetic(8) + "@new.com";
        String newPassword = RandomStringUtils.randomAlphabetic(8);
        String newName = RandomStringUtils.randomAlphabetic(8);
        User updatedUser = new User(newEmail, newPassword, newName);

        Response response = UserApi.updateUserWithAuth(updatedUser, accessToken);

        response.then()
                .statusCode(200)
                .body("success", is(true))
                .body("user.email", equalTo(newEmail.toLowerCase()))
                .body("user.name", equalTo(newName));
    }

    @Test
    @DisplayName("Изменение email пользователя без авторизации")
    public void updateEmailWithoutAuthTest() {
        String newEmail = RandomStringUtils.randomAlphabetic(8) + "@new.com";
        User updatedUser = new User(newEmail, user.getPassword(), user.getName());

        Response response = UserApi.updateUserWithoutAuth(updatedUser);

        response.then()
                .statusCode(401)
                .body("success", is(false))
                .body("message", equalTo("You should be authorised"));
    }

    @Test
    @DisplayName("Изменение имени пользователя без авторизации")
    public void updateNameWithoutAuthTest() {
        String newName = RandomStringUtils.randomAlphabetic(8);
        User updatedUser = new User(user.getEmail(), user.getPassword(), newName);

        Response response = UserApi.updateUserWithoutAuth(updatedUser);

        response.then()
                .statusCode(401)
                .body("success", is(false))
                .body("message", equalTo("You should be authorised"));
    }

    @Test
    @DisplayName("Изменение пароля пользователя без авторизации")
    public void updatePasswordWithoutAuthTest() {
        String newPassword = RandomStringUtils.randomAlphabetic(8);
        User updatedUser = new User(user.getEmail(), newPassword, user.getName());

        Response response = UserApi.updateUserWithoutAuth(updatedUser);

        response.then()
                .statusCode(401)
                .body("success", is(false))
                .body("message", equalTo("You should be authorised"));
    }

    @AfterEach
    public void tearDown() {
        deleteUserIfExists();
    }

}