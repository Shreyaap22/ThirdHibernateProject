package com.third.ThirdHibernetUpdateProject;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;




public class App 
{
	public static void main( String[] args )
    {
        Scanner sc = new Scanner(System.in);
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        
        Session session = factory.openSession();
        Transaction transaction = session.beginTransaction();
        
        System.out.println("Enter id of a student to update staff name and roll");
        int id = sc.nextInt();
        Staff obj = session.get(Staff.class, id);
        if(obj != null) {
        	System.out.println("Enter new name and new role");
        	String name = sc.next();
        	String role = sc.next();
        	obj.setStaffName(name);
        	obj.setRole(role);
        	System.out.println("Updated succesfully");
        }else {
        	System.out.println("Student with" + id + "not found");
        }
        
        transaction.commit();
        session.close();
        factory.close();
        sc.close();
    }
}
