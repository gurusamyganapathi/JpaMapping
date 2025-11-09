package com.example.runner;

import com.example.entity.Address;
import com.example.entity.Company;
import com.example.entity.Employee;
import com.example.entity.Task;
import com.example.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Arrays;
import java.util.HashSet;

@Component
public class DataJpaMappingRunner {

} /*{

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public void run(String[] args) throws Exception {


        Address addr = new Address();
        addr.setStreet("10 Pallavaram");
        addr.setCity("Chennai");


        Company c1 = new Company();
        c1.setCompanyName("TCS");
        Company c2 = new Company();
        c2.setCompanyName("Infosys");


        Employee emp = new Employee();
        emp.setName("Gurusamy");
        emp.setDepartment("Development");
        emp.setAddress(addr);
        emp.getCompanies().addAll(new HashSet<>(Arrays.asList(c1, c2)));


        Task t1 = new Task();
        t1.setTaskName("Create API");
        t1.setEmployee(emp);

        Task t2 = new Task();
        t2.setTaskName("Fix Bugs");
        t2.setEmployee(emp);

        emp.getTasks().addAll(Arrays.asList(t1, t2));


        employeeRepository.save(emp);

        System.out.println("Data inserted successfully!");
        employeeRepository.findAll().forEach(e -> {
            System.out.println("Employee: " + e.getName());
            System.out.println("Address: " + e.getAddress().getStreet() + ", " + e.getAddress().getCity());
            e.getTasks().forEach(t -> System.out.println("Task: " + t.getTaskName()));
            e.getCompanies().forEach(c -> System.out.println("Company: " + c.getCompanyName()));
        });
    }
}*/