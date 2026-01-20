package com.example.lab8_database.controller;

import com.example.lab8_database.model.Employee;
import com.example.lab8_database.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    // 1. Danh sách
    @GetMapping("/employees")
    public String showList(Model model) {
        model.addAttribute("listNV", service.getAllEmployees());
        return "list-employees";
    }

    // 2. Form Thêm mới
    @GetMapping("/add-employee")
    public String showAddForm(Model model) {
        model.addAttribute("employee", new Employee());
        return "form-employee";
    }

    // 3. Form Sửa (Lấy ID từ URL -> Tìm NV -> Đổ vào Form)
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Integer id, Model model) {
        Employee emp = service.getEmployeeById(id);
        model.addAttribute("employee", emp);
        return "form-employee"; // Tái sử dụng form thêm mới
    }

    // 4. Lưu (Dùng chung cho cả Thêm và Sửa)
    @PostMapping("/save-employee")
    public String saveEmployee(@Valid @ModelAttribute("employee") Employee emp,
                               BindingResult result) {
        if (result.hasErrors()) {
            return "form-employee";
        }
        service.saveEmployee(emp);
        return "redirect:/employees";
    }

    // 5. Xóa
    @GetMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable("id") Integer id) {
        service.deleteEmployee(id);
        return "redirect:/employees";
    }
}