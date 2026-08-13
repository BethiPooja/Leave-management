//package com.example.leave_management_system.Controller;
//
//import com.example.leave_management_system.Model.LeaveApplication;
//import com.example.leave_management_system.Service.ManagerService;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/manager")
//public class ManagerController {
//
//    private final ManagerService managerService;
//
//    public ManagerController(ManagerService managerService) {
//        this.managerService = managerService;
//    }
//
//    @GetMapping("/requests")
//    public List<LeaveApplication> getPendingRequests() {
//
//        return managerService.getPendingRequests();
//    }
//    @PutMapping("/requests/{id}/approve")
//    public LeaveApplication approveLeave(
//            @PathVariable Long id) {
//
//        return managerService.approveLeave(id);
//    }
//
//    @PutMapping("/requests/{id}/reject")
//    public LeaveApplication rejectLeave(
//            @PathVariable Long id,
//            @RequestParam String comments) {
//
//        return managerService.rejectLeave(id, comments);
//    }
//}