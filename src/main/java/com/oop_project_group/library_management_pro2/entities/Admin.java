package com.oop_project_group.library_management_pro2.entities;



import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "admin_tbl")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Admin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long adminId;

    private String adminName;

    @Column(unique = true, nullable = false)
    private String adminEmail;

    private String adminPassword;

    private String adminPhone;

    private String adminRole;


    private Boolean isActive = true;
}