package com.framework.demo.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.framework.demo.dto.Employee;

public class EmployeeDao 
{
//	private static final EntityManagerFactory factory=Persistence.createEntityManagerFactory("development");
	public static void insertEmployee(int employeeID,String employeeName,String email,long contact)
	{
		EntityManagerFactory factory=Persistence.createEntityManagerFactory("development");
		Employee emp=new Employee();
			emp.setEmployeeID(employeeID);
			emp.setEmployeeName(employeeName);
			emp.setEmail(email);
			emp.setContact(contact);
			EntityManager em=factory.createEntityManager();
			EntityTransaction et=em.getTransaction();
			et.begin();
			em.persist(emp);
			et.commit();
			System.out.println("Inserted successfully");
	}
	public static void updateEmployee(int employeeID)
	{
		EntityManagerFactory factory=Persistence.createEntityManagerFactory("development");
		EntityManager em=factory.createEntityManager();
		EntityTransaction et=em.getTransaction();
		Employee emp=em.find(Employee.class, employeeID);
		if(emp!=null)
		{
			emp.setEmployeeName("Apple");
			et.begin();
			em.merge(emp);
			et.commit();
			System.out.println("Updated successfully");
		}
		else {
			System.out.println("Employee not existed!");
		}
	}
	public static void findEmployee(int employeeID)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
		EntityManager manager1 = factory.createEntityManager();
		EntityManager manager2 = factory.createEntityManager();
		Employee emp1=manager1.find(Employee.class,employeeID);
		Employee emp2=manager1.find(Employee.class,employeeID);
		Employee emp3=manager2.find(Employee.class,employeeID);
//		if(emp!=null)
//		{
//			System.out.println(emp.getEmployeeID());
//			System.out.println(emp.getEmployeeName());
//			System.out.println(emp.getEmail());
//			System.out.println(emp.getContact());
//		}
	}
	public static void delete(int employeeID)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
		EntityManager manager = factory.createEntityManager();
		EntityTransaction et=manager.getTransaction();
		Employee emp=manager.find(Employee.class,employeeID);
		if(emp!=null)
		{
			et.begin();
			manager.remove(emp);
			et.commit();
			System.out.println("Deleted successfully");
		}
		else {
			System.out.println("No id found!");
		}
	}
}