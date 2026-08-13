package com.example.leave_management_system.Controller;
import com.example.leave_management_system.Model.LeaveApplication;
import com.example.leave_management_system.Service.LeaveTypeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leave-types")
public class LeaveTypeController {

    private final LeaveTypeService service;

    public LeaveTypeController(LeaveTypeService service) {
        this.service = service;
    }

    @GetMapping
    public List<LeaveApplication> getAll() {
        return service.getAll();
    }

    @PostMapping
    public LeaveApplication add(@RequestBody LeaveApplication leaveApplication) {
        return service.add(leaveApplication);
    }

    @GetMapping("/{id}")
    public LeaveApplication getById(@PathVariable Long id) {
        return service.getById(id);
    }

//    @PutMapping("/{id}")
//    public LeaveApplication update(
//            @PathVariable Long id,
//            @RequestBody LeaveApplication leaveType) {
//
//        return service.update(id,null);
//    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Leave type deleted";
    }
}