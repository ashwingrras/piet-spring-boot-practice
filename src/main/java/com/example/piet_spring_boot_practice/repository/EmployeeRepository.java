package com.example.piet_spring_boot_practice.repository;


import com.example.piet_spring_boot_practice.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;


public interface EmployeeRepository extends JpaRepository<Employee, Long> {



}
