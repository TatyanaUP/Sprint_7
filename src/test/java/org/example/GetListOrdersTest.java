package org.example;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.http.ContentType;
import org.junit.Test;

import java.util.List;

import static io.restassured.RestAssured.given;
import static org.example.constants.ApiEndpoint.*;
import static org.hamcrest.Matchers.instanceOf;


public class GetListOrdersTest extends BaseApiTest {

    @Test
    @DisplayName("Получение списка заказов")
    @Description("Проверка, что при запросе списка заказов возвращается код 200 и тело ответа содержит список в поле orders")
    public void getListOrders () {

        given().log().all().get(GET_LIST_ORDER).then().log().all()
                .statusCode(200).contentType(ContentType.JSON).body("orders", instanceOf(List.class));
    }                             //ответ упакуется в JSON      //в теле найдем поле и сделаем его вывод списком
}
