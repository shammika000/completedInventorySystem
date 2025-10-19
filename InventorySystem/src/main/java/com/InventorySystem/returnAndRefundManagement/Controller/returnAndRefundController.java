package com.InventorySystem.returnAndRefundManagement.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import com.InventorySystem.returnAndRefundManagement.model.returnAndRefund;
import com.InventorySystem.returnAndRefundManagement.Service.ReturnAndRefundService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/returns")
public class returnAndRefundController {

    private final ReturnAndRefundService Service;

    public returnAndRefundController(ReturnAndRefundService service) {
        this.Service = service;
    }

    // ---------- CRUD ----------
    @PostMapping
    public returnAndRefund create(@RequestBody returnAndRefund request) {
        return Service.create(request);
    }

    @PutMapping("/{id}")
    public returnAndRefund update(@PathVariable Long id, @RequestBody returnAndRefund request) {
        return Service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        Service.delete(id);
    }

    @GetMapping("/{id}")
    public returnAndRefund getById(@PathVariable Long id) {
        try {
            return Service.getById(id);
        } catch (RuntimeException e) {
            // දත්ත නොමැති විට 404 Not Found response එකක් යවනවා
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "ReturnAndRefund not found with id: " + id, e);
        }
    }

    @GetMapping
    public List<returnAndRefund> getAll() {
        return Service.getAll();
    }

    // ---------- Use Cases ----------
    @PostMapping("/process")
    public returnAndRefund processReturn(@RequestBody returnAndRefund request) {
        return Service.processReturn(request);
    }

    @GetMapping("/transaction/{transactionId}")
    public returnAndRefund getByTransactionId(@PathVariable String transactionId) {
        try {
            return Service.getByTransactionId(transactionId);
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "ReturnAndRefund not found with transactionId: " + transactionId, e);
        }
    }
     @PutMapping("/{id}/approve")
    public returnAndRefund approve(@PathVariable Long id) {
        return Service.approveReturn(id);
    }

    @PutMapping("/{id}/reject")
    public returnAndRefund reject(@PathVariable Long id, @RequestParam String reason) {
        return Service.rejectReturn(id, reason);
    }


}
