package org.example.objects;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor //зависимость lombok в пом позволяет обходиться без гет, сет, и полного констр-ра

public class CourierModel {
    private String login;
    private String password;
    private String firstName;

    public CourierModel(String login, String password) {
        this.login = login;
        this.password = password;
    }
}
