package org.example;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.http.ContentType;
import org.example.objects.CourierSteps;
import org.example.objects.OrderData;
import org.example.objects.OrderSteps;
import org.junit.Test;

import static org.hamcrest.Matchers.equalTo;
import static org.apache.http.HttpStatus.*;

public class TakeOrderTest extends BaseApiCreateCourierTest {

    @Test
    @DisplayName("Успешное принятие заказа курьером")
    @Description("Проверка, что курьер может принять существующий заказ по его id и courierId (ожидается код 200 и ok: true)")
    public void takeOrder() {
        int courierId = CourierSteps.courierLogin(courier).then().statusCode(SC_OK).extract().path("id");

        OrderData order = new OrderData(null);
        int orderTrack = OrderSteps.orderCreate(order).then()
                .statusCode(SC_CREATED).contentType(ContentType.JSON).extract().path("track");

        int orderId = OrderSteps.getOrderByTrack(orderTrack).then()
                .statusCode(SC_OK)
                .body("order.track", equalTo(orderTrack))
                .extract().path("order.id");

        OrderSteps.acceptOrder(orderId, courierId)
                .then()
                .statusCode(SC_OK)
                .body("ok", equalTo(true));
    }

    @Test
    @DisplayName("Попытка принять несуществующий заказ курьером")
    @Description("Проверка, что при попытке принять заказ с несуществующим id возвращается ошибка 404")
    public void takeInvalidOrder() {
        int courierId = CourierSteps.courierLogin(courier).then().statusCode(SC_OK).extract().path("id");

        OrderData order = new OrderData(null);
        int orderTrack = OrderSteps.orderCreate(order).then()
                .statusCode(SC_CREATED).contentType(ContentType.JSON).extract().path("track");

        int orderId = OrderSteps.getOrderByTrack(orderTrack).then()
                .statusCode(SC_OK)
                .body("order.track", equalTo(orderTrack))
                .extract().path("order.id");

        OrderSteps.acceptOrder(orderId + 100, courierId)
                .then()
                .statusCode(SC_NOT_FOUND)
                .body("message", equalTo("Заказ не найден"));
    }

    @Test
    @DisplayName("Попытка принять заказ без указания id")
    @Description("Проверка, что при отправке запроса без id заказа возвращается ошибка 400")
    public void takeInvalidNotIdOrder() {
        int courierId = CourierSteps.courierLogin(courier).then().statusCode(SC_OK).extract().path("id");

        OrderSteps.acceptOrder(null, courierId)
                .then()
                .statusCode(SC_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для поиска"));
    }


}
