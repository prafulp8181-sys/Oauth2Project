package com.oauth2.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.oauth2.api.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
