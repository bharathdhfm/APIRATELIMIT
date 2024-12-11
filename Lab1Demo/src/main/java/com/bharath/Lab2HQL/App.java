package com.bharath.Lab2HQL;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.bharath.Lab1Demo.Student;

public class App {
	
	
	public static void main(String [] args) {
		Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
		SessionFactory sf = cfg.buildSessionFactory();
		Session s = sf.openSession();
		Transaction tx = s.beginTransaction();
		//Hql query to retriew student data
		List<Student> studs = s.createQuery("from Student",Student.class).list();
		for(Student stu : studs) {
			System.out.println(stu);
		}
	}

}
