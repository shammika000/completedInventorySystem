package com.InventorySystem.notification.Controller;

import com.InventorySystem.notification.model.LowStockAlert;
import com.InventorySystem.notification.Service.NotificationsandAlertsService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/api/alerts")
public class NotificationsandAlertsController {

    private final NotificationsandAlertsService alertService;

    public NotificationsandAlertsController(NotificationsandAlertsService alertService) {
        this.alertService = alertService;
    }

    // Endpoint to trigger stock check (JSON response)
    @PostMapping("/check")
    @ResponseBody
    public String checkStockLevels() {
        alertService.checkStockLevels();
        return "Stock levels checked, alerts generated if needed.";
    }

    // Get all alerts (JSON response)
    @GetMapping
    @ResponseBody
    public List<LowStockAlert> getAlerts() {
        return alertService.getAllAlerts();
    }

    // Acknowledge alert (JSON response)
    @PostMapping("/{id}/acknowledge")
    @ResponseBody
    public LowStockAlert acknowledge(@PathVariable Long id) {
        return alertService.acknowledgeAlert(id);
    }

    // Thymeleaf page to view alerts
    @GetMapping("/view")
    public String viewAlertsPage(Model model) {
        model.addAttribute("alerts", alertService.getAllAlerts());
        return "alerts"; // maps to alerts.html in templates folder
    }

    @DeleteMapping("/{id}")
    @ResponseBody
    public String deleteAlert(@PathVariable Long id) {
        alertService.deleteAlert(id);
        return "Alert with ID " + id + " has been deleted.";
    }

    @PostMapping("/create")
    @ResponseBody
    public LowStockAlert manuallyCreateAlert(@RequestParam String productName, @RequestParam int currentQuantity) {
        return alertService.createAlert(productName, currentQuantity);
    }

    @ExceptionHandler(IllegalStateException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST) // Returns HTTP 400
    @ResponseBody
    public String handleIllegalStateException(IllegalStateException ex) {
        return ex.getMessage();
    }

    // NEW: Endpoint to check stock for a single product by ID and create an alert if low
    @PostMapping("/check/{productId}")
    @ResponseBody
    public String checkSpecificProduct(@PathVariable Integer productId) {
        try {
            alertService.checkAndCreateAlertForProduct(productId);
            return "Alert created successfully for Product ID: " + productId;
        } catch (IllegalStateException e) {
            // Handles both 'Not Low Stock' and 'Duplicate Alert' cases
            return e.getMessage();
        } catch (RuntimeException e) {
            return "Error: " + e.getMessage();
        }
    }
}
