package com.example.lab8_database.repository;

import com.example.lab8_database.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    // JpaRepository đã có sẵn các hàm: findAll, save, findById, deleteById...
    // Bạn không cần viết code gì thêm ở đây cả!
}