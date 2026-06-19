package com.example.payroll;


import java.time.LocalDate;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;


public class App {


    public static void main(String[] args) {


        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Employee.class)
                .buildSessionFactory();



        EmployeeDAO dao = new EmployeeDAO(factory);



        // INSERT EMPLOYEE

        Employee emp = new Employee(
                "Harsha",
                "IT",
                50000,
                LocalDate.of(2026, 6, 19)
        );


        dao.saveEmployee(emp);



        // READ EMPLOYEE

        Employee e = dao.getEmployee(1);


        if(e != null) {

            System.out.println(e.getEmployeeName());
            System.out.println(e.getDepartment());
            System.out.println(e.getSalary());

        }



        // UPDATE EMPLOYEE

        e.setSalary(70000);

        dao.updateEmployee(e);



        // DELETE EMPLOYEE

        // dao.deleteEmployee(1);



        factory.close();


    }

}