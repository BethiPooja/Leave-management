package com.example.leave_management_system.Service;

import com.example.leave_management_system.Model.LeaveApplication;
import com.example.leave_management_system.Repository.LeaveTypeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeaveTypeService {

    private final LeaveTypeRepository repository;

    public LeaveTypeService(LeaveTypeRepository repository) {
        this.repository = repository;
    }

    public List<LeaveApplication> getAll() {
        return repository.findAll();
    }

    public LeaveApplication add(LeaveApplication leaveType) {
        return repository.save(leaveType);
    }

    public LeaveApplication getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Leave type not found"));
    }

    // DELETE
    public void delete(Long id) {
        repository.deleteById(id);
    }
}