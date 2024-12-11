package com.bharath.Lab1Demo;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App 
{
    public static void main( String[] args ) throws ParseException
    {
      Configuration con = new Configuration().configure().addAnnotatedClass(Student.class);
      SessionFactory sf = con.buildSessionFactory();
      
      Scanner sc =  new Scanner(System.in);
      while(true) {
    	  System.out.println("Choose option 1.Insert 2.Fetch 3.update 4.Delete 5.exit");
    	  int option = sc.nextInt();
    	  sc.nextLine();
    	  
    	  switch (option) {
    	  case 1:
    		  insertStudent(sf , sc);
    		  break;
    	  case 2:
    		  fetchStudent(sf,sc);
    		  break;
    	  case 3:
    		  updateStudent(sf,sc);
    		  break;
    	  case 4:
    		  deleteStudent(sf,sc);
    		  break;
    	  case 5:
    		  sf.close();
    		  return;
    		  
    	default:
    		System.out.println("Invalid Option . Try Again");
    	
    		    }
      }
    	
   }
    
    public static void insertStudent(SessionFactory sf , Scanner sc) throws ParseException{
    	Session session = sf.openSession();
    	Transaction tx = session.beginTransaction();
    	
    	Student s = new Student();
    	 System.out.print("Enter student ID: ");
         s.setId(sc.nextInt());
         sc.nextLine();  // Consume newline
         System.out.print("Enter student name: ");
         s.setName(sc.nextLine());
         System.out.print("Enter student gender: ");
         s.setGender(sc.nextLine());
         System.out.print("Enter department: ");
         s.setDepartment(sc.nextLine());
         System.out.print("Enter program: ");
         s.setProgram(sc.nextLine());
         System.out.print("Enter date of birth (dd/MM/yyyy): ");
         s.setDob(new SimpleDateFormat("dd/MM/yyyy").parse(sc.nextLine()));
         System.out.print("Enter contact number: ");
         s.setContactNumber(sc.nextLine());
         System.out.print("Is student graduated? (true/false): ");
         s.setGraduated(sc.nextBoolean());
         System.out.print("Enter CGPA: ");
         s.setCgpa(sc.nextDouble());
         System.out.print("Enter number of backlogs: ");
         s.setNoOfBacklogs(sc.nextInt());

         session.save(s);
         tx.commit();
         session.close();
         System.out.println("Student record inserted.");
    }
    
    
    public static void updateStudent(SessionFactory sf, Scanner sc) {
    	Session session = sf.openSession();
    	Transaction tx = session.beginTransaction();
    	System.out.print("Enter student ID to update: ");
    	int id =sc.nextInt();
    	sc.nextLine();
    	Student s = session.get(Student.class, id);
    	if (s!=null) {
    		System.out.println("Enter the new name");
    		s.setName(sc.nextLine());
    		System.out.println("Enter the new department");
    		s.setDepartment(sc.nextLine());
    		
    		session.update(s);
    		tx.commit();
    		System.out.println("Student record updated");
    	}
    	else {
    		System.out.println("Student not found");
    	}
    	
    	
    }
    
    public static void fetchStudent(SessionFactory sf, Scanner sc) {
    	Session session = sf.openSession();
    	
    	
    	System.out.println("Enter the Student id To fetch");
    	int id = sc.nextInt();
    	sc.nextLine();
    	Student s = session.get(Student.class, id);
    	if (s!=null) {
    		System.out.println("Student Details: " + s.getName() + ", " + s.getDepartment() + ", " + s.getCgpa());
    	}
    	else {
    		System.out.println("Student Record not found");
    	}
    	session.close();
    }
    public static void deleteStudent(SessionFactory sf, Scanner sc) {
    	Session session = sf.openSession();
    	Transaction tx = session.beginTransaction();
    	System.out.println("Enter the Student id to delete");
    	int id = sc.nextInt();
    	Student s = session.get(Student.class, id);
    	if (s!=null) {
    		session.delete(s);
    		tx.commit();
    		System.out.println("Student deleted");
    	}
    	else {
    		System.out.println("Student not found");
    		
    	}
    }
}
