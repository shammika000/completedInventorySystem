package com.InventorySystem.returnAndRefundManagement.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ReturnsPageController {

    @GetMapping("/returns")
    public String returns(Model model) {
        // Page can render with empty list; AJAX fills content
        model.addAttribute("returns", java.util.Collections.emptyList());
        return "returns";
    }
}




