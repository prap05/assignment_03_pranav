package com.admins.pranav.controller;

import com.admins.pranav.entity.Admin;
import com.admins.pranav.services.AdminServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admins")   // <<--- IMPORTANT
public class AdminController {

    @Autowired
    private AdminServices adminServices;

    @PostMapping
    public Admin createAdmin(@RequestBody Admin admin) {
        return adminServices.createAdmin(admin);
    }

    @GetMapping
    public List<Admin> getAllAdmins() {
        return adminServices.getAllAdmins();
    }

    @GetMapping("/{id}")
    public Admin getAdminById(@PathVariable Long id) {
        return adminServices.getAdminById(id);
    }

    @PutMapping("/{id}")
    public Admin updateAdmin(@PathVariable Long id, @RequestBody Admin admin) {
        return adminServices.updateAdmin(id, admin);
    }

    @DeleteMapping("/{id}")
    public void deleteAdmin(@PathVariable Long id) {
        adminServices.deleteAdmin(id);
    }
}
