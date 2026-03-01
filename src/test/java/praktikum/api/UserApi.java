package praktikum.api;

import io.qameta.allure.Step;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import praktikum.config.Config;
import praktikum.data.User;

import static io.restassured.RestAssured.given;

public class UserApi {

    @Step("Обновление пользователя с авторизацией")
    public static Response updateUserWithAuth(User updatedUser, String accessToken) {
        return given()
                .filters(new AllureRestAssured())
                .contentType(ContentType.JSON)
                .header("Authorization", accessToken)
                .body(updatedUser)
                .patch(Config.USER_ENDPOINT);
    }

    @Step("Обновление пользователя без авторизации")
    public static Response updateUserWithoutAuth(User updatedUser) {
        return given()
                .filters(new AllureRestAssured())
                .contentType(ContentType.JSON)
                .body(updatedUser)
                .patch(Config.USER_ENDPOINT);
    }
}