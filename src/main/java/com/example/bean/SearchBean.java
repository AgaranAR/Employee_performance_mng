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
public class SearchBean implements Serializable {
    private String q;
    private Role role;
    private BigDecimal minSalary;
    private BigDecimal maxSalary;

    private EmployeeRepository repo = new EmployeeRepository();

    public List<Employee> getResults() {
        try {
            return repo.search(q, role, minSalary, maxSalary);
        } catch (Exception ex) {
            // If JPA isn't available or an error occurs, avoid blowing up the whole view.
            System.err.println("Search failed: " + ex.getMessage());
            ex.printStackTrace();
            return java.util.Collections.emptyList();
        }
    }

    public String getQ() {
        return q;
    }

    public void setQ(String q) {
        this.q = q;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public BigDecimal getMinSalary() {
        return minSalary;
    }

    public void setMinSalary(BigDecimal minSalary) {
        this.minSalary = minSalary;
    }

    public BigDecimal getMaxSalary() {
        return maxSalary;
    }

    public void setMaxSalary(BigDecimal maxSalary) {
        this.maxSalary = maxSalary;
    }
}
