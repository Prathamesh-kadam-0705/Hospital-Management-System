package com.example.hospitalManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.hospitalManagementSystem.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long>{

}
