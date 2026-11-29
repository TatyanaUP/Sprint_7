package org.example;

import io.restassured.RestAssured;
import org.junit.After;
import org.junit.Before;

public class BaseApiTest {

    @Before //не забываем объявлять метод после Аннотации
    public void setUp() {
        RestAssured.baseURI = "https://qa-scooter.praktikum-services.ru";

    }

}
