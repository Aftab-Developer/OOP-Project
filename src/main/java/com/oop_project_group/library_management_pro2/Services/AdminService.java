
package com.oop_project_group.library_management_pro2.Services;

import com.oop_project_group.library_management_pro2.entities.Admin;
import com.oop_project_group.library_management_pro2.repositries.AdminRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final AdminRepository adminRepositry;

    // Create Admin
    public Admin createAdmin(
            String admin_name,
            String admin_email,
            String admin_password,
            String admin_phone,
            String admin_role
    ) {

        Admin admin = Admin.builder()
                .adminName(admin_name)
                .adminEmail(admin_email)
                .adminPassword(admin_password)
                .adminPhone(admin_phone)
                .adminRole(admin_role)
                .isActive(true)
                .build();

        return adminRepositry.save(admin);
    }

    // Update Admin
    public Admin updateAdmin(
            Long admin_id,
            String admin_name,
            String admin_email,
            String admin_password,
            String admin_phone,
            String admin_role
    ) {

        Optional<Admin> admin = adminRepositry.findById(admin_id);

        if (admin.isPresent()) {

            Admin findedAdmin = admin.get();

            findedAdmin.setAdminName(admin_name);
            findedAdmin.setAdminEmail(admin_email);
            findedAdmin.setAdminPhone(admin_phone);
            findedAdmin.setAdminRole(admin_role);

            if (admin_password != null && !admin_password.isBlank()) {
                findedAdmin.setAdminPassword(admin_password);
            }

            adminRepositry.save(findedAdmin);

            return findedAdmin;

        } else {
            return null;
        }
    }

    // Get Admin By ID
    public Admin getAdmin(Long id) {

        Optional<Admin> foundAdmin = adminRepositry.findById(id);

        return foundAdmin.orElse(null);
    }

    // Get Admin By Email
    public Admin getAdmin(String email) {

        Optional<Admin> foundAdmin =
                adminRepositry.findByAdminEmail(email);

        return foundAdmin.orElse(null);
    }

    // Get All Admins
    public List<Admin> getAllAdmins() {

        return adminRepositry.findAll();
    }

    // Delete Admin
    public Admin deleteAdmin(Long admin_id) {

        Optional<Admin> admin = adminRepositry.findById(admin_id);

        if (admin.isPresent()) {

            Admin findedAdmin = admin.get();

            adminRepositry.delete(findedAdmin);

            return findedAdmin;

        } else {
            return null;
        }
    }

    // Admin Login
    public Admin loginAdmin(String admin_email, String admin_password) {

        Optional<Admin> admin =
                adminRepositry.findByAdminEmail(admin_email);

        if (admin.isPresent()) {

            Admin findedAdmin = admin.get();

            if (Boolean.TRUE.equals(findedAdmin.getIsActive())
                    && findedAdmin.getAdminPassword().equals(admin_password)) {

                return findedAdmin;
            }

            return null;

        } else {
            return null;
        }
    }
}
