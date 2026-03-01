package praktikum.test;

import io.restassured.response.Response;
import org.junit.jupiter.api.*;
import praktikum.api.OrderApi;
import praktikum.base.BaseTest;
import praktikum.data.OrderTestData;

import static org.hamcrest.Matchers.*;

@DisplayName("Получение заказов пользователя")
public class GetUserOrdersTest extends BaseTest {

    @BeforeEach
    public void setUp() {
        createUser();
        OrderApi.createOrderWithAuth(
                OrderTestData.getValidIngredients(),
                accessToken);
    }

    @Test
    @DisplayName("Получение заказов авторизованного пользователя")
    public void getUserOrdersWithAuthTest() {

        Response response = OrderApi.getUserOrdersWithAuth(accessToken);

        response.then()
                .statusCode(200)
                .body("success", is(true))
                .body("orders", notNullValue())
                .body("total", notNullValue())
                .body("totalToday", notNullValue());
    }

    @Test
    @DisplayName("Получение заказов неавторизованного пользователя")
    public void getUserOrdersWithoutAuthTest() {

        Response response = OrderApi.getUserOrdersWithoutAuth();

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
