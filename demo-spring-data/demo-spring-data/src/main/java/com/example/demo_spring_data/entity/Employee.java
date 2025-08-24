package com.example.demo_spring_data.entity;

import jakarta.persistence.Entity;

import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "employees")
public class Employee {

        @Id
        private String employeeId;  // custom ID
        private String employeeName;
        private String employeeEmail;
        private String location;

        // Getters & Setters
        public String getEmployeeId() {
            return employeeId;
        }
        public void setEmployeeId(String employeeId) {
            this.employeeId = employeeId;
        }
        public String getEmployeeName() {
            return employeeName;
        }
        public void setEmployeeName(String employeeName) {
            this.employeeName = employeeName;
        }
        public String getEmployeeEmail() {
            return employeeEmail;
        }
        public void setEmployeeEmail(String employeeEmail) {
            this.employeeEmail = employeeEmail;
        }
        public String getLocation() {
            return location;
        }
        public void setLocation(String location) {
            this.location = location;
        }
}
