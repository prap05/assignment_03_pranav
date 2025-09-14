package com.admins.pranav.services;

import com.admins.pranav.entity.Admin;
import java.util.List;

public interface AdminServices {
    Admin createAdmin(Admin admin);
    List<Admin> getAllAdmins();
    Admin getAdminById(Long id);
    Admin updateAdmin(Long id, Admin admin);
    void deleteAdmin(Long id);
}
