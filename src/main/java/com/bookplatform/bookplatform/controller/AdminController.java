package com.bookplatform.bookplatform.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import com.bookplatform.bookplatform.service.AdminService;
import com.bookplatform.bookplatform.entity.User;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.List;

@RestController
public class AdminController {

    @GetMapping("/admin/test")
    public String adminTest() {
        return "Welcome Admin!";
    }
    @DeleteMapping("/admin/delete-test")
    public String deleteTest() {
        return "Delete Works";
    }
    private final AdminService adminService;
    public AdminController(
            AdminService adminService
    ) {
        this.adminService =
                adminService;
    }
    @GetMapping("/admin/users")
    public List<User> getAllUsers() {
        return adminService.getAllUsers();
    }
    @DeleteMapping("/admin/users/{id}")
    public String deleteUser(
            @PathVariable Long id
    ) {
        adminService.deleteUser(id);
        return "User Deleted";
    }
}
