package com.model;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


public class Launch {
	public static void main(String[] args) {
		Configuration cfg = new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(Employee.class);
		SessionFactory sf = cfg.buildSessionFactory();
		Session s= sf.openSession();
		
//		Employee e1 = new Employee(3, "Kakali", "kakali@gmaill.com", "8947394234");
//		Employee e2 = new Employee(4, "Ankur", "ankur@gmaill.com", "0984352234");
//		Employee e3 = new Employee(5, "Srijan", "srijan@gmaill.com", "05892459");
//		
//		s.save(e1);
//		s.save(e2);
//		s.save(e3);
		Employee e = s.get(Employee.class, 1);
		System.out.println(e);
		
		Transaction t = s.beginTransaction();
		t.commit();
	}
}
