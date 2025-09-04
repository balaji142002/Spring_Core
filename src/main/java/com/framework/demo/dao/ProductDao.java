package com.framework.demo.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.framework.demo.dto.Product;

public class ProductDao {
	public static void insert(int pid,String pname,double price) {
		Product product=new Product();
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
		EntityManager manager = factory.createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		product.setPid(pid);
		product.setPname(pname);
		product.setPrice(price);
		transaction.begin();
		manager.persist(product);
		transaction.commit();
	}
	public static void update(int pid) {
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
		EntityManager manager = factory.createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		Product pro=manager.find(Product.class, pid);
		if(pro!=null) {
			pro.setPname(null);
			transaction.begin();
			manager.merge(pro);
			transaction.commit();
		}
		else {
			System.out.println("Try again");
		}
	}
	public static void delete(int pid) {
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
		EntityManager manager = factory.createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		Product pro=manager.find(Product.class, pid);
		if(pro!=null) {
			transaction.begin();
			manager.remove(pro);
			transaction.commit();
		}
		else {
			System.out.println("Try again");
		}
	}
}
