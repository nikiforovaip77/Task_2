package praktikum.test;

import io.restassured.response.Response;
import org.junit.jupiter.api.*;
import praktikum.api.OrderApi;
import praktikum.base.BaseTest;
import praktikum.data.OrderTestData;

import static org.hamcrest.Matchers.*;

@DisplayName("Создание заказа")
public class CreateOrderTest extends BaseTest {

    @BeforeEach
    public void setUp() {
        createUser();
    }

    @Test
    @DisplayName("Создание заказа с авторизацией и валидными ингредиентами")
    public void createOrderWithAuthAndValidIngredientsTest() {

        Response response = OrderApi.createOrderWithAuth(
                OrderTestData.getValidIngredients(),
                accessToken);

        response.then()
                .statusCode(200)
                .body("success", is(true))
                .body("name", notNullValue())
                .body("order.number", notNullValue());
    }

    @Test
    @DisplayName("Создание заказа без авторизации с валидными ингредиентами")
    public void createOrderWithoutAuthWithValidIngredientsTest() {

        Response response = OrderApi.createOrderWithoutAuth(
                OrderTestData.getValidIngredients());

        response.then()
                .statusCode(200)
                .body("success", is(true))
                .body("name", notNullValue())
                .body("order.number", notNullValue());
    }

    @Test
    @DisplayName("Создание заказа с авторизацией без ингредиентов")
    public void createOrderWithAuthWithoutIngredientsTest() {

        Response response = OrderApi.createOrderWithAuth(
                OrderTestData.getEmptyIngredients(),
                accessToken);

        response.then()
                .statusCode(400)
                .body("success", is(false))
                .body("message", equalTo("Ingredient ids must be provided"));
    }

    @Test
    @DisplayName("Создание заказа без авторизации без ингредиентов")
    public void createOrderWithoutAuthWithoutIngredientsTest() {

        Response response = OrderApi.createOrderWithoutAuth(
                OrderTestData.getEmptyIngredients());

        response.then()
                .statusCode(400)
                .body("success", is(false))
                .body("message", equalTo("Ingredient ids must be provided"));
    }

    @Test
    @DisplayName("Создание заказа с авторизацией с неверным хешем ингредиентов")
    public void createOrderWithAuthWithInvalidIngredientsTest() {

        Response response = OrderApi.createOrderWithAuth(
                OrderTestData.getInvalidIngredients(),
                accessToken);

        response.then()
                .statusCode(500)
                .contentType("text/html; charset=utf-8")
                .body(containsString("Internal Server Error"));
    }

    @Test
    @DisplayName("Создание заказа без авторизации с неверным хешем ингредиентов")
    public void createOrderWithoutAuthWithInvalidIngredientsTest() {

        Response response = OrderApi.createOrderWithoutAuth(
                OrderTestData.getInvalidIngredients());

        response.then()
                .statusCode(500)
                .contentType("text/html; charset=utf-8")
                .body(containsString("Internal Server Error"));
    }

    @AfterEach
    public void tearDown() {
        deleteUserIfExists();
    }
}