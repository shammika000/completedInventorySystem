package com.InventorySystem.productManagement.Login;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@Deprecated
public class LoginController {

    @GetMapping("/login-product")
    public String homePage() {
        return "login";
    }
}