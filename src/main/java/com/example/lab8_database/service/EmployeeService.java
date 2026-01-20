package com.example.lab8_database.service;

import com.example.lab8_database.model.Employee;
import com.example.lab8_database.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repo;

    // Lấy tất cả
    public List<Employee> getAllEmployees() {
        return repo.findAll();
    }

    // Lưu hoặc Cập nhật (Nếu có ID thì update, không ID thì insert)
    public void saveEmployee(Employee emp) {
        repo.save(emp);
    }

    // Lấy theo ID (dùng cho chức năng Sửa)
    public Employee getEmployeeById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    // Xóa theo ID
    public void deleteEmployee(Integer id) {
        repo.deleteById(id);
    }
}