package com.example.autowire.annotation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Manager {
    private Employee employee;

    @Autowired
    @Qualifier("employee")
//    public Manager(Employee employee) {
//        this.employee = employee;
//    } // uncomment this then comment qualifier as it does not work with constructor

    @Override
    public String toString() {
        return "Manager{" +
                "employee=" + employee +
                '}';
    }
}

