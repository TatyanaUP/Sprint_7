package org.example;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.example.objects.CourierModel;
import org.example.objects.CourierSteps;
import org.junit.Test;


import static org.apache.http.HttpStatus.*;
import static org.example.objects.CourierData.*;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class LoginCourierTest extends BaseApiCreateCourierTest{



    @Test
    @DisplayName("Успешная авторизация курьера")
    @Description("Проверка, что курьер может авторизоваться с валидными логином и паролем (ожидается код 200 и возврат id)")
    public void loginCourierSuccess () {
    CourierModel courier = new CourierModel(LOGIN, PASSWORD);
    CourierSteps.courierLogin(courier)
            .then()
            .statusCode(SC_OK)
            .body("id", notNullValue()); //notNullValue() - значение существует и оно не пустое
    }

    @Test
    @DisplayName("Авторизация курьера без пароля")
    @Description("Проверка, что при авторизации без передачи пароля возвращается ошибка 400")
    public void loginCourierWithoutPasswordNotSuccess () {
        CourierModel courierInvalid = new CourierModel(LOGIN, null);
        CourierSteps.courierLogin(courierInvalid)
                .then()
                .log().all()
                .statusCode(SC_BAD_REQUEST)
                .body("message", equalTo( "Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("Авторизация курьера без логина")
    @Description("Проверка, что при авторизации без передачи логина возвращается ошибка 400")
    public void loginCourierWithoutLoginNotSuccess () {
        CourierModel courierInvalid = new CourierModel(null, PASSWORD );
        CourierSteps.courierLogin(courierInvalid)
                .then()
                .log().all()
                .statusCode(SC_BAD_REQUEST)
                .body("message", equalTo( "Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("Авторизация курьера без логина и пароля")
    @Description("Проверка, что при авторизации с пустыми логином и паролем возвращается ошибка 400")
    public void loginCourierWithoutLoginAndPasswordNotSuccess () {
        CourierModel courierInvalid = new CourierModel(null, null );
        CourierSteps.courierLogin(courierInvalid)
                .then()
                .log().all()
                .statusCode(SC_BAD_REQUEST)
                .body("message", equalTo( "Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("Авторизация курьера с неверным паролем")
    @Description("Проверка, что при вводе неверного пароля возвращается ошибка 404")
    public void loginCourierInvalidPasswordNotSuccess () {

        CourierModel courierInvalid = new CourierModel(LOGIN, PASSWORD +1);
        CourierSteps.courierLogin(courierInvalid)
                .then()
                .log().all()
                .statusCode(SC_NOT_FOUND)
                .body("message", equalTo( "Учетная запись не найдена"));
    }
    @Test
    @DisplayName("Авторизация курьера с неверным логином")
    @Description("Проверка, что при вводе несуществующего логина возвращается ошибка 404")
    public void loginCourierInvalidLoginNotSuccess () {

        CourierModel courierInvalid = new CourierModel(LOGIN + 1, PASSWORD);
        CourierSteps.courierLogin(courierInvalid)
                .then()
                .log().all()
                .statusCode(SC_NOT_FOUND)
                .body("message", equalTo( "Учетная запись не найдена"));
    }
}
