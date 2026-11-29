package org.example.objects;

import io.qameta.allure.Step;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static org.example.constants.ApiEndpoint.CREATE_ORDER;
import static org.example.constants.ApiEndpoint.GET_ORDER_T;
import static org.hamcrest.Matchers.notNullValue;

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
}
