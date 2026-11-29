package org.example.objects;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter

public class OrderData {

    private String firstName = "Анна";
    private String lastName = "Петрова";
    private String address = "Мира, 1";
    private String metroStation = "1";
    private String phone = "89995559955";
    private int rentTime = 2;
    private String deliveryDate = "2025-03-03";
    private String comment = "Закат такой красивый";

    private List<String> color;
    public OrderData(List<String> color){
        this.color = color;
    }
}
