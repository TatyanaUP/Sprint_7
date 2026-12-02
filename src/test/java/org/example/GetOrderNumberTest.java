package org.example;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.http.ContentType;
import org.example.objects.OrderData;
import org.example.objects.OrderSteps;
import org.junit.Test;

import java.util.List;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.instanceOf;
import static org.apache.http.HttpStatus.*;

public class GetOrderNumberTest extends BaseApiTest {
    @Test
    @DisplayName("Получение заказа по его номеру трека")
    @Description("Проверка, что при запросе заказа по существующему track возвращается код 200 и объект заказа с этим track")
    public void getOrderNumber () {

        OrderData order = new OrderData(List.of("BLACK", "GREY"));

        int track = OrderSteps.orderCreate(order)
                .then()
                .statusCode(SC_CREATED)
                .body("track", instanceOf(Integer.class))
                .extract().path("track");

        OrderSteps.getOrderByTrack(track)
                .then()
                .statusCode(SC_OK)
                .contentType(ContentType.JSON)
                .body("order.track", equalTo(track));
    }
    @Test
    @DisplayName("Получение заказа с несуществующим номером трека")
    @Description("Проверка, что запрос с несуществующим track возвращает ошибку 404 и сообщение «Заказ не найден»")
    public void getOrderInvalidTrackNotSuccess() {
        OrderData order = new OrderData(List.of("BLACK", "GREY"));

        int track = OrderSteps.orderCreate(order)
                .then()
                .statusCode(SC_CREATED)
                .extract().path("track");

        OrderSteps.getOrderByTrack(track + 100)
                .then()
                .statusCode(SC_NOT_FOUND)
                .body("message", equalTo("Заказ не найден"));
    }
    @Test
    @DisplayName("Получение заказа без номера трека")
    @Description("Проверка, что запрос без параметра t возвращает ошибку 400 и сообщение «Недостаточно данных для поиска»")
    public void getOrderWithoutTrackNotSuccess() {
        OrderSteps.getOrderByTrack(null)
                .then()
                .statusCode(SC_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для поиска"));
    }

}
