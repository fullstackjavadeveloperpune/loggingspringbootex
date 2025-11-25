package com.fullstack.controller;

import com.fullstack.model.Employee;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/employees")
@Slf4j
public class EmployeeController {

    List<Employee> employeeList = new ArrayList<>();

    @PostMapping("/add")
    public ResponseEntity<Employee> addEmployee(@RequestBody Employee employee) {

        log.info("@@@@@@@@Trying to add data for Employee: {}", employee.getEmpName());
        log.debug("Inside addEmployee method in API Layer");
        log.error("error logs");
        log.trace("Employee Controller at Line Number 25");
        log.warn("warning logs");

        employeeList.add(employee);
        return new ResponseEntity<>(employee, HttpStatus.CREATED);
    }

    @GetMapping("/findall")
    public ResponseEntity<List<Employee>> findAll() {
        return new ResponseEntity<>(employeeList, HttpStatus.OK);
    }
}
