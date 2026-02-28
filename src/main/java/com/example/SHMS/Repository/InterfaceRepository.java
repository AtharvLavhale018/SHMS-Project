package com.example.SHMS.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.SHMS.DTO.Department;

public interface InterfaceRepository extends JpaRepository<Department, Long>{

}
