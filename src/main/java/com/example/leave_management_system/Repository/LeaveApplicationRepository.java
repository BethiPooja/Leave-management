package com.example.leave_management_system.Repository;

import com.example.leave_management_system.Model.LeaveApplication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LeaveApplicationRepository
        extends JpaRepository<LeaveApplication, Long> {

    List<LeaveApplication> findByStatus(String status);

    List<LeaveApplication> findByUserId(Long userId);
}