package org.example.objects;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;
import static org.example.constants.ApiEndpoint.*;




public class CourierSteps {

    @Step("Создание курьера")
    public static Response courierCreate(CourierModel courier){
        return  given() //начало цепочки, дано
                .log().all() // включает логирование указывает выводить все
                .contentType(ContentType.JSON)/*.contentType(ContentType.JSON)
                            Устанавливает HTTP-заголовок Content-Type: application/json. Это говорит серверу,
                             что мы присылаем данные именно в формате JSON */
                .body(courier)//Прикрепляет к запросу само тело — сформированную ранее JSON-строку
                .post(CREATE_COURIER_PATH) //Отправляет HTTP-запрос методом POST на эндпоинт /api/v1/courier склеивает с Before
                .then() //затем
                .extract().response();
                /* • .extract().response();
	• .extract() — команда «извлечь» данные из ответа сервера вместо того, чтобы проверять их прямо здесь.
	• .response() — указывает извлечь весь объект ответа целиком, чтобы вернуть его в тест и уже там делать проверки (statusCode, body и т.д.).
*/
    }
    @Step("Авторизация курьера")
    public static Response courierLogin(CourierModel courier) { //логинимся
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(courier)
                .post(LOGIN_COURIER_PATH)
                .then()
                .extract().response();
    }
    @Step("Удаление курьера с ID: {courierId}")
    public static Response courierDelete (Integer courierId) {
        return given()
                .log().all()
                .delete(DELETE_COURIER_PATH + courierId)
                .then()
                .extract().response(); //извлекаем, возвращаем наружу
    }
}
