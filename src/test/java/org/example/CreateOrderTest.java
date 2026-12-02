package org.example;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.example.objects.OrderData;
import org.example.objects.OrderSteps;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.List;

import static org.apache.http.HttpStatus.SC_CREATED;
import static org.hamcrest.Matchers.notNullValue;

@RunWith(Parameterized.class)
public class CreateOrderTest extends BaseApiTest{
    private List<String> color;

    public CreateOrderTest(List<String> color) {
        this.color = color;
    }

    @Parameterized.Parameters (name = "Цвет - {0}")
    public static Object[][] getColor() {
        return new Object[][] {
                {List.of("BLACK", "GREY")},
                {List.of("BLACK")},
                {List.of("GREY")},
                {List.of()}
        };
    }


    @Test
    @DisplayName("Успешное создание заказа с разными цветами самоката")
    @Description("Проверка, что заказ успешно создается при выборе одного из цветов (BLACK, GREY), обоих цветов или без указания цвета (ожидается код 201 и номер track)")
    public void createOrderTest(){
        OrderData order = new OrderData(color);
        OrderSteps.orderCreate(order).then().log().all().log().all()
                .statusCode(SC_CREATED)
                .body("track", notNullValue());

    }

}
