package org.example.useremployee1.restController;

import org.example.useremployee1.model.Employee;
import org.example.useremployee1.model.User;
import org.example.useremployee1.repositories.EmployeeRepository;
import org.example.useremployee1.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class EmployeeRestController {

    @Autowired
    EmployeeRepository employeeRepository;

    @Autowired
    UserRepository userRepository;

    @GetMapping("/employee")
    public List<Employee> getEmployees() {
        return employeeRepository.findAll();
    }

    @PostMapping("/employee")
    public Employee addEmployee(@RequestBody Employee employee) {
        User user = employee.getUser();
        user = userRepository.save(user);
        employee.setUser(user);
        return employeeRepository.save(employee);
    }




}
