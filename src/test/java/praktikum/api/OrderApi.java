package praktikum.api;

import io.qameta.allure.Step;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import praktikum.config.Config;

import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class OrderApi {

    @Step("Создание заказа с авторизацией")
    public static Response createOrderWithAuth(List<String> ingredients, String accessToken) {
        return given()
                .filters(new AllureRestAssured())
                .contentType(ContentType.JSON)
                .header("Authorization", accessToken)
                .body(Map.of("ingredients", ingredients))
                .post(Config.ORDERS_ENDPOINT);
    }

    @Step("Создание заказа без авторизации")
    public static Response createOrderWithoutAuth(List<String> ingredients) {
        return given()
                .filters(new AllureRestAssured())
                .contentType(ContentType.JSON)
                .body(Map.of("ingredients", ingredients))
                .post(Config.ORDERS_ENDPOINT);
    }

    @Step("Получение заказов пользователя с авторизацией")
    public static Response getUserOrdersWithAuth(String accessToken) {
        return given()
                .filters(new AllureRestAssured())
                .header("Authorization", accessToken)
                .get(Config.ORDERS_ENDPOINT);
    }

    @Step("Получение заказов пользователя без авторизации")
    public static Response getUserOrdersWithoutAuth() {
        return given()
                .filters(new AllureRestAssured())
                .get(Config.ORDERS_ENDPOINT);
    }
}