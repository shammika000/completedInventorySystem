package com.InventorySystem.returnAndRefundManagement.Service;

import com.InventorySystem.returnAndRefundManagement.model.returnAndRefund;
import com.InventorySystem.returnAndRefundManagement.model.returnStatus;
import com.InventorySystem.returnAndRefundManagement.Repository.returnAndRefundRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ReturnAndRefundServiceImpl implements ReturnAndRefundService {

    private final returnAndRefundRepository repository;

    public ReturnAndRefundServiceImpl(returnAndRefundRepository repository) {
        this.repository = repository;
    }

    @Override
    public returnAndRefund create(returnAndRefund request) {
        return repository.save(request);
    }

    @Override
    public returnAndRefund update(Long id, returnAndRefund request) {
        returnAndRefund existing = getById(id);
        existing.setReason(request.getReason());
        existing.setReturnType(request.getReturnType());
        existing.setStatus(request.getStatus());
        existing.setRefundAmount(request.getRefundAmount());
        return repository.save(existing);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public returnAndRefund getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("ReturnAndRefund not found with id: " + id));
    }

    @Override
    public List<returnAndRefund> getAll() {
        return repository.findAll();
    }

    @Override
    public returnAndRefund processReturn(returnAndRefund request) {
        request.setStatus(returnStatus.PENDING);
        return repository.save(request);
    }

    @Override
    public returnAndRefund getByTransactionId(String transactionId) {
        return repository.findByTransactionId(transactionId)
                .orElseThrow(() -> new RuntimeException("ReturnAndRefund not found with transactionId: " + transactionId));
    }

    @Override
    public returnAndRefund approveReturn(Long id) {
        returnAndRefund existing = getById(id);
        existing.setStatus(returnStatus.APPROVED);
        return repository.save(existing);
    }

    @Override
    public returnAndRefund rejectReturn(Long id, String reason) {
        returnAndRefund existing = getById(id);
        existing.setStatus(returnStatus.REJECTED);
        existing.setReason(reason); // Reject reason එක save කරනවා
        return repository.save(existing);
    }
}