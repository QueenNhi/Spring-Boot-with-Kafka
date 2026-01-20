package com.example.lab8_database.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity // 1. Đánh dấu đây là Entity
@Table(name = "tbl_employee") // 2. Tên bảng trong DB
public class Employee {

    @Id // 3. Khóa chính
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 4. Tự động tăng (Auto Increment)
    private Integer id;

    @NotBlank(message = "Tên không được để trống")
    @Size(min = 3, message = "Tên phải > 3 ký tự")
    private String name;

    @Min(value = 100, message = "Lương phải >= 100")
    private Double salary;

    private String department;

    // Constructor rỗng bắt buộc cho JPA
    public Employee() {}

    // Getter & Setter (BẮT BUỘC)
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Double getSalary() { return salary; }
    public void setSalary(Double salary) { this.salary = salary; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
}