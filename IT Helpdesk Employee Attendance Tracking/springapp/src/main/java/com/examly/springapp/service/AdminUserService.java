package com.examly.springapp.service;

import com.examly.springapp.model.AdminUser;
import java.util.List;

public interface AdminUserService {
    AdminUser saveAdmin(AdminUser admin);
    AdminUser getAdminById(Long id);
    List<AdminUser> getAllAdmins();
}