package com.oop_project_group.library_management_pro2.repositries;

import com.oop_project_group.library_management_pro2.entities.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AdminRepository extends JpaRepository<Admin, Long> {

    Optional<Admin> findByAdminEmail(String admin_email);

}