package org.example;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.http.ContentType;
import org.example.objects.OrderSteps;
import org.junit.Test;

import java.util.List;

import static org.hamcrest.Matchers.instanceOf;


public class GetListOrdersTest extends BaseApiTest {

    @Test
    @DisplayName("Получение списка заказов")
    @Description("Проверка, что при запросе списка заказов возвращается код 200 и тело ответа содержит список в поле orders")
    public void getListOrders () {

        OrderSteps.getListOrders().then().log().all()
                .statusCode(200)
                .contentType(ContentType.JSON) //ответ упакуется в JSON
                .body("orders", instanceOf(List.class));
    }           //в теле найдем поле и сделаем его вывод списком
}
