package com.example.payroll;




import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;


public class EmployeeDAO {


    private SessionFactory factory;


    // Constructor
    public EmployeeDAO(SessionFactory factory) {

        this.factory = factory;

    }



    // CREATE - Insert Employee
    public void saveEmployee(Employee employee) {


        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();


        session.persist(employee);


        tx.commit();

        session.close();


        System.out.println("Employee saved successfully");

    }




    // READ - Get Employee by ID
    public Employee getEmployee(int id) {


        Session session = factory.openSession();


        Employee employee =
                session.get(Employee.class, id);


        session.close();


        return employee;

    }




    // UPDATE Employee
    public void updateEmployee(Employee employee) {


        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();


        session.merge(employee);


        tx.commit();

        session.close();


        System.out.println("Employee updated successfully");

    }




    // DELETE Employee
    public void deleteEmployee(int id) {


        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();


        Employee employee =
                session.get(Employee.class, id);



        if(employee != null) {

            session.remove(employee);

        }


        tx.commit();

        session.close();


        System.out.println("Employee deleted successfully");

    }


}
