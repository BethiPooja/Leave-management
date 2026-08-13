//package com.example.leave_management_system.Service;
//
//import com.example.leave_management_system.Model.LeaveApplication;
//import com.example.leave_management_system.Repository.LeaveTypeRepository;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDateTime;
//import java.util.List;
//
//@Service
//public class ManagerService {
//
//    private final LeaveTypeRepository repository;
//
//    public ManagerService(LeaveTypeRepository repository) {
//        this.repository = repository;
//    }
//
//    // Get all pending leave requests
//    public List<LeaveApplication> getPendingRequests() {
//
//        return repository.findByStatus("PENDING");
//    }
//
//    // Approve leave
//    public LeaveApplication approveLeave(Long id) {
//
//        LeaveApplication leave = repository.findById(id)
//                .orElseThrow(() ->
//                        new RuntimeException("Leave request not found"));
//
//        leave.setStatus("APPROVED");
//        leave.setReviewedOn(LocalDateTime.now());
//
//        return repository.save(leave);
//    }
//
//    // Reject leave
//    public LeaveApplication rejectLeave(
//            Long id,
//            String comments) {
//
//        LeaveApplication leave = repository.findById(id)
//                .orElseThrow(() ->
//                        new RuntimeException("Leave request not found"));
//
//        leave.setStatus("REJECTED");
//        leave.setComments(comments);
//        leave.setReviewedOn(LocalDateTime.now());
//
//        return repository.save(leave);
//    }
//}