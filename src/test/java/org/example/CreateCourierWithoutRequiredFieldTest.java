package org.example;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.example.objects.CourierModel;
import org.example.objects.CourierSteps;
import org.junit.After;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static org.example.objects.CourierData.*;
import static org.example.objects.CourierSteps.courierCreate;
import static org.hamcrest.Matchers.equalTo;
import static org.apache.http.HttpStatus.*;

@RunWith(Parameterized.class) // параметризация, чтоб ее помнить...)

public class CreateCourierWithoutRequiredFieldTest extends BaseApiTest{

    private final String login;
    private final String password;
    private final String firstName;

    public CreateCourierWithoutRequiredFieldTest(String login, String password, String firstName) {
        this.login = login;
        this.password = password;
        this.firstName = firstName;
    }

    @Parameterized.Parameters(name = "Тест {index}: login={0}, password={1}, firstName={2}")
    public static Object[][] getCourierData() {
        return new Object[][]{
                {LOGIN, null, null},       // без пароля
                {null, PASSWORD, null},    // без логина
                {null, null, FIRST_NAME}   // без логина и пароля
        };
    }

    @Test

    @DisplayName("Создание курьера без обязательных полей")
    @Description("Проверка, что API возвращает код 400 и сообщение об ошибке, если не переданы логин, пароль или оба поля сразу")

    public void testCreateCourierWithoutRequiredFieldNotSuccess() {

        CourierModel courier = new CourierModel(login, password, firstName);

        courierCreate(courier)
                .then()
                .log().all()
                .statusCode(SC_BAD_REQUEST)
                .assertThat().body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }


    @After
    public void cleanUp() { //код для удаления курьера
        CourierModel courier = new CourierModel(LOGIN, PASSWORD);
       Integer courierID =  CourierSteps.courierLogin(courier).then().extract().path("id"); //.path() - ищет поле
        if (courierID != null) {
            CourierSteps.courierDelete(courierID).then().statusCode(SC_OK);
        }

    }
}
