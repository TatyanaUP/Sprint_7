package org.example;

import org.example.objects.CourierModel;
import org.example.objects.CourierSteps;
import org.junit.After;
import org.junit.Before;

import static org.example.objects.CourierData.LOGIN;
import static org.example.objects.CourierData.PASSWORD;

public class BaseApiCreateCourierTest extends BaseApiTest {
    protected CourierModel courier;

    @Before
    public void setUpCourier() {
        courier = new CourierModel(LOGIN, PASSWORD);
        CourierSteps.courierCreate(courier).then().log().all().statusCode(201);
    }

    @After
    public void cleanUp() { //код для удаления курьера
        Integer courierID = CourierSteps.courierLogin(courier).then().extract().path("id"); //.path() - ищет поле
        if (courierID != null) {
            CourierSteps.courierDelete(courierID).then().statusCode(200);
        }
    }
}
