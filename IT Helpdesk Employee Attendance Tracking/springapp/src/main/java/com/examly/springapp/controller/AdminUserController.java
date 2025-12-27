package com.examly.springapp.controller;

import com.examly.springapp.model.AdminUser;
import com.examly.springapp.service.AdminUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminUserController {

    @Autowired
    private AdminUserService adminUserService;

    @PostMapping("/create")
    public ResponseEntity<AdminUser> addAdmin(@RequestBody AdminUser admin) {
        AdminUser savedAdmin = adminUserService.saveAdmin(admin);
        return ResponseEntity.ok(savedAdmin);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AdminUser> getAdminById(@PathVariable Long id) {
        AdminUser admin = adminUserService.getAdminById(id);
        if (admin != null) {
            return ResponseEntity.ok(admin);
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<AdminUser> updateAdmin(@PathVariable Long id, @RequestBody AdminUser admin) {
        admin.setId(id);
        AdminUser updatedAdmin = adminUserService.saveAdmin(admin);
        return ResponseEntity.ok(updatedAdmin);
    }

    @GetMapping
    public ResponseEntity<List<AdminUser>> getAllAdmins() {
        List<AdminUser> admins = adminUserService.getAllAdmins();
        return ResponseEntity.ok(admins);
    }
}
