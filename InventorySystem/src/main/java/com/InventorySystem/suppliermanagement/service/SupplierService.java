package com.InventorySystem.suppliermanagement.service;

import com.InventorySystem.suppliermanagement.model.Supplier;
import com.InventorySystem.suppliermanagement.repository.SupplierRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class SupplierService {

    @Autowired
    private SupplierRepository supplierRepository;

    public List<Supplier> getAllActiveSuppliers() {
        return supplierRepository.findByIsActiveTrue();
    }

    public Optional<Supplier> getSupplierById(Long id) {
        return supplierRepository.findBySupplierIdAndIsActiveTrue(id);
    }

    public Supplier addSupplier(Supplier supplier) {

        validateEmail(supplier.getEmail());
        validatePhone(supplier.getPhone());

        if (supplierRepository.existsByName(supplier.getName())) {
            throw new RuntimeException("Supplier with name " + supplier.getName() + " already exists");
        }

        return supplierRepository.save(supplier);
    }

    public Supplier updateSupplier(Long id, Supplier supplierDetails) {

        validateEmail(supplierDetails.getEmail());
        validatePhone(supplierDetails.getPhone());

        Optional<Supplier> optionalSupplier = supplierRepository.findById(id);

        if (optionalSupplier.isPresent()) {
            Supplier supplier = optionalSupplier.get();
            supplier.setName(supplierDetails.getName());
            supplier.setContactPerson(supplierDetails.getContactPerson());
            supplier.setEmail(supplierDetails.getEmail());
            supplier.setPhone(supplierDetails.getPhone());
            supplier.setAddress(supplierDetails.getAddress());
            supplier.setCategory(supplierDetails.getCategory());

            return supplierRepository.save(supplier);
        } else {
            throw new RuntimeException("Supplier not found with id: " + id);
        }
    }

    public boolean deleteSupplier(Long id) {
        Optional<Supplier> optionalSupplier = supplierRepository.findById(id);

        if (optionalSupplier.isPresent()) {
            Supplier supplier = optionalSupplier.get();
            supplier.setIsActive(false);
            supplierRepository.save(supplier);
            return true;
        } else {
            return false;
        }
    }

    public List<Supplier> getSuppliersByCategory(String category) {
        return supplierRepository.findByCategory(category);
    }

    // validation methods

    private void validateEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new RuntimeException("Email is required");
        }
        if (!email.contains("@")) {
            throw new RuntimeException("Email must contain '@' symbol");
        }

        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            throw new RuntimeException("Please provide a valid email address");
        }
    }

    private void validatePhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            throw new RuntimeException("Phone number is required");
        }

        String cleanPhone = phone.replaceAll("\\s", "");

        if (!cleanPhone.matches("^[\\d+]+$")) {
            throw new RuntimeException("Phone number must contain only digits and +");
        }

        if (cleanPhone.length() < 7 || cleanPhone.length() > 15) {
            throw new RuntimeException("Phone number must be between 7 and 15 characters");
        }
    }
}