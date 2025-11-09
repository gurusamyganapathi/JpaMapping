package com.example.entity;

import javax.persistence.*;
import java.util.*;

@Entity
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String companyName;

    @ManyToMany(mappedBy = "companies")
    private Set<Employee> employees = new HashSet<>();

    public Long getId() {
        return id;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public Set<Employee> getEmployees() {
        return employees;
    }
}