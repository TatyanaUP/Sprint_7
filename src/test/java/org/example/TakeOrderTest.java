package org.example;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.http.ContentType;
import org.example.objects.CourierModel;
import org.example.objects.CourierSteps;
import org.example.objects.OrderData;
import org.example.objects.OrderSteps;
import org.junit.Test;

import static io.restassured.RestAssured.given;
import static org.example.constants.ApiEndpoint.GET_ORDER_T;
import static org.hamcrest.Matchers.equalTo;
import static org.example.constants.ApiEndpoint.TAKE_ORDER;

public class TakeOrderTest extends BaseApiCreateCourierTest {

    @Test
    @DisplayName("Успешное принятие заказа курьером")
    @Description("Проверка, что курьер может принять существующий заказ по его id и courierId (ожидается код 200 и ok: true)")
    public void takeOrder() {
        int courierId = CourierSteps.courierLogin(courier).then().statusCode(200).extract().path("id");

        OrderData order = new OrderData(null);
        int orderTrack = OrderSteps.orderCreate(order).then()
                .statusCode(201).contentType(ContentType.JSON).extract().path("track");

        int orderId = OrderSteps.getOrderByTrack(orderTrack).then()
                .statusCode(200)
                .body("order.track", equalTo(orderTrack))
                .extract().path("order.id");

        given().pathParam("id", orderId).queryParam("courierId", courierId).log().all()
                .put(TAKE_ORDER + "{id}")
                .then().log().body()
                .statusCode(200)
                .body("ok", equalTo(true));
    }

    @Test
    @DisplayName("Попытка принять несуществующий заказ курьером")
    @Description("Проверка, что при попытке принять заказ с несуществующим id возвращается ошибка 404")
    public void takeInvalidOrder() {
        int courierId = CourierSteps.courierLogin(courier).then().statusCode(200).extract().path("id");

        OrderData order = new OrderData(null);
        int orderTrack = OrderSteps.orderCreate(order).then()
                .statusCode(201).contentType(ContentType.JSON).extract().path("track");

        int orderId = OrderSteps.getOrderByTrack(orderTrack).then()
                .statusCode(200)
                .body("order.track", equalTo(orderTrack))
                .extract().path("order.id");

        given().pathParam("id", orderId + 100).queryParam("courierId", courierId).log().all()
                .put(TAKE_ORDER + "{id}")
                .then().log().all()
                .statusCode(404)
                .body("message", equalTo("Заказ не найден"));
    }

    @Test
    @DisplayName("Попытка принять заказ без указания id")
    @Description("Проверка, что при отправке запроса без id заказа возвращается ошибка 400")
    public void takeInvalidNotIdOrder() {
        int courierId = CourierSteps.courierLogin(courier).then().statusCode(200).extract().path("id");

        given().queryParam("courierId", courierId).log().all()
                .put(TAKE_ORDER)
                .then().log().all()
                .statusCode(400)
                .body("message", equalTo("Недостаточно данных для поиска"));
    }


}
