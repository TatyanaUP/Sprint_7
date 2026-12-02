package org.example;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.example.objects.CourierModel;
import org.example.objects.CourierSteps;
import org.junit.After;
import org.junit.Test;

import static org.example.objects.CourierData.*;
import static org.example.objects.CourierSteps.courierCreate;
import static org.hamcrest.Matchers.equalTo;
import static org.apache.http.HttpStatus.*;

public class CreateCourierWithRequiredFieldTest extends BaseApiTest{

    @Test
    @DisplayName("Успешное создание курьера")
    @Description("Проверка, что курьер создается при передаче всех валидных данных (ожидается код 201 и ok: true)")
    public void testCreateCourierSuccess() {
        CourierModel courier = new CourierModel(LOGIN, PASSWORD, FIRST_NAME);

        courierCreate(courier)
                .then()
               .log().all()
               .statusCode(201)// убеждается, что сервер вернул HTTP-статус 201 Created (запись успешно создана)
               .body("ok", equalTo(true)); /*2 проверка: парсит JSON-ответ от сервера, находит в нём поле "ok"
               и с помощью матчера equalTo(true) из библиотеки Hamcrest проверяет, что его значение равно булевому true */

    }

    @Test
    @DisplayName("Создание курьера без необязательного поля firstName")
    @Description("Проверка, что можно создать курьера, поле firstName действительно является необязательным (ожидаем код 201)")
    public void testCreateCourierWithoutFirstNameSuccess() {
        CourierModel courier = new CourierModel(LOGIN, PASSWORD);

        courierCreate(courier)
                .then()
                .log().all()
                .statusCode(SC_CREATED)
                .body("ok", equalTo(true));
    }

    @Test
    @DisplayName("Создание двух одинаковых курьеров")
    @Description("Проверка, что нельзя создать курьера с логином, который уже есть в системе (ожидается код 409)")
    public void testCreateDuplicateCourierNotSuccess() {
        CourierModel courier = new CourierModel(LOGIN, PASSWORD, FIRST_NAME);

        courierCreate(courier)
                .then()
                .statusCode(SC_CREATED);

        courierCreate(courier)
                .then()
                .log().all()
                .statusCode(SC_CONFLICT)
                .assertThat().body("message", equalTo("Этот логин уже используется"));
        //тест валится на несоответствии с message из документации с фактическим
    }
    @After
    public void cleanUp() { //код для удаления курьера
        CourierModel courier = new CourierModel(LOGIN, PASSWORD);
       Integer courierID =  CourierSteps.courierLogin(courier)
               .then()
               .extract().path("id"); //.path() - ищет поле
        if (courierID != null) {
            CourierSteps.courierDelete(courierID).then().statusCode(SC_OK);
        }

    }
}
