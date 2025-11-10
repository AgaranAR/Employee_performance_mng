package com.example.bean;

import com.example.model.Employee;
import com.example.model.Role;
import com.example.repo.EmployeeRepository;

import javax.enterprise.context.RequestScoped;
import javax.inject.Named;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

@Named
@RequestScoped
public class EmployeeBean implements Serializable {
    private EmployeeRepository repo = new EmployeeRepository();
    private Employee employee = new Employee();

    public String create() {
        if (employee.getSalary() == null)
            employee.setSalary(BigDecimal.ZERO);
        repo.save(employee);
        employee = new Employee();
        return "dashboard.xhtml?faces-redirect=true";
    }

    public List<Employee> search(String q) {
        return repo.search(q, null, null, null);
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public Role[] getRoles() {
        return Role.values();
    }

    // Return all employees (used by select lists)
    public List<Employee> getAllEmployees() {
        return repo.search(null, null, null, null);
    }
}
