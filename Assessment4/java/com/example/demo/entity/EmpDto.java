package com.example.demo.entity;

import java.time.LocalDate;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class EmpDto {


        private Integer empId;

        @NotBlank(message = "Name is required")
        @Size(min = 3, max = 25, message = "Name must be 3-25 characters")
        @Pattern(regexp = "^[A-Za-z]+$", message = "Only alphabets allowed")
        private String empName;

        @NotNull(message = "Salary can't be empty!")
        @Min(value = 1000, message = "Salary must be at least 1000")
        @Max(value = 500000, message = "Salary must be less than 500000")
        private Double empSal;

        @NotNull(message = "Date should not be blank!")
        @FutureOrPresent(message = "Date must be today or future")
        private LocalDate empDoj;

        @NotBlank(message="Department can't be empty")
        @Pattern(regexp = "^(hr|pr)$", message = "Dept must be hr or pr")
        private String deptName;
    

	public Integer getEmpId() {
		return empId;
	}

	public void setEmpId(Integer empId) {
		this.empId = empId;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public Double getEmpSal() {
		return empSal;
	}

	public void setEmpSal(Double empSal) {
		this.empSal = empSal;
	}

	public LocalDate getEmpDoj() {
		return empDoj;
	}

	public void setEmpDoj(LocalDate empDoj) {
		this.empDoj = empDoj;
	}

	public String getDeptName() {
		return deptName;
	}

	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}

    
}