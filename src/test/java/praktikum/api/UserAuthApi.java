package praktikum.api;

import io.qameta.allure.Step;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import praktikum.config.Config;
import praktikum.data.User;
import praktikum.data.Login;

import static io.restassured.RestAssured.given;

//HTTP-запросы: создание пользователя, логин пользователем, изменение пользователя, удаление пользователя
public class UserAuthApi {

    @Step("Создание пользователя")
    public static Response registerUser(User user) {
        return given()
                .filters(new AllureRestAssured())
                .contentType(ContentType.JSON)
                .body(user)
                .post(Config.REGISTER_ENDPOINT);
    }

    @Step("Авторизация пользователем")
    public static Response loginUser(Login login) {
        return given()
                .filters(new AllureRestAssured())
                .contentType(ContentType.JSON)
                .body(login)
                .post(Config.LOGIN_ENDPOINT);
    }

    @Step("Удаление пользователя")
    public static Response deleteUser(String accessToken) {
        return given()
             //   .baseUri(Config.BASE_URL)
                .header("Authorization", accessToken)
                .delete(Config.USER_ENDPOINT);
    }

    @Step("Получение токена доступа из ответа")
    public static String getAccessToken(Response response) {
        return response.path("accessToken");
    }
}