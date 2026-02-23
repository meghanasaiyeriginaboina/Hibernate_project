package com.example.maveenHpro2;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public class App 
{
    public static void main( String[] args )
    {
    	Scanner src = new Scanner(System.in);
    	
      StandardServiceRegistry ssr = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
      Metadata md = new MetadataSources(ssr).getMetadataBuilder().build();
      SessionFactory sf = md.buildSessionFactory();
      Session s = sf.openSession();
      Transaction t = s.beginTransaction();
      login l = new login();
      System.out.println("Enter email");
      l.setEmail(src.next());
      System.out.println("Enter Password");
      l.setPassword(src.next());
      System.out.println("Enter Name");
      l.setName(src.next());
      s.persist(l);
      
      t.commit();
      sf.close();
      s.close();
      System.out.println("successfully data inserted");
    }
}