package org.example.objects;

import io.qameta.allure.Step;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static org.example.constants.ApiEndpoint.*;

public class OrderSteps {
    @Step("Создание заказа")
    public static Response orderCreate(OrderData order) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(order)
                .post(CREATE_ORDER)
                .then()
                .log().all()
                .extract().response();
    }
    @Step("Получение заказа по номеру трека: {track}")
    public static Response getOrderByTrack(Integer track) {
        return given()
                .log().uri()
                .queryParam("t", track)
                .get(GET_ORDER_T)
                .then()
                .log().body()
                .extract().response();
    }
    @Step("Получение списка заказов")
    public static Response getListOrders() {
        return given().log().all().get(GET_LIST_ORDER).then()
                .extract().response();
    }
    @Step("Принятие заказа (id={orderId}) курьером (courierId={courierId})")
    public static Response acceptOrder(Integer orderId, Integer courierId) {
        var request = given()
                .log().all()
                .queryParam("courierId", courierId);

        if (orderId != null) {
            return request
                    .pathParam("id", orderId)
                    .put(TAKE_ORDER + "{id}")
                    .then()
                    .log().all()
                    .extract().response();
        } else {
            return request
                    .put(TAKE_ORDER)
                    .then()
                    .log().all()
                    .extract().response();
        }
    }
}
