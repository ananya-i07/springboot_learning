package com.demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Arrays;
import java.util.List;

/*
public class Main {
    public static void main(String[] args) {
     Student s1;
     s1=new Student();
      // s1.setsName("Arjun");
      // s1.setRollNo(10);
      // s1.setsAge(21);
     //Student s2 = null;
       /* Configuration cfg = new org.hibernate.cfg.Configuration();
        cfg.addAnnotatedClass(com.demo.Student.class);
        cfg.configure();

        SessionFactory sf = new org.hibernate.cfg.Configuration()
                .addAnnotatedClass(com.demo.Student.class)
                .configure()
                .buildSessionFactory();     //cfg.buildSessionFactory();
        Session session = sf.openSession();
        s1= session.get(Student.class,3);
        //Transaction transaction = session.beginTransaction();
        //session.persist(s1);
        //transaction.commit();
       // s2 = session.get(Student.class,4);
        Transaction transaction = session.beginTransaction();
        //session.merge(s1);
        session.remove(s1);
        transaction.commit();
        session.close();
        sf.close();
        System.out.println(s1);
    }
  }
*/


// for table alien

    public class Main{
        public static void main(String[] args) {

            Laptop l1=new Laptop();
            l1.setLid(1);
            l1.setBrand("asus");
            l1.setModel("rug");
            l1.setRam(64);

            Laptop l2=new Laptop();
            l2.setLid(2);
            l2.setBrand("dell");
            l2.setModel("xps");
            l2.setRam(32);

            Laptop l3=new Laptop();
            l3.setLid(3);
            l3.setBrand("Apple");
            l3.setModel("Mackbook air");
            l3.setRam(32);

            Alien a1=new Alien();
            a1.setAid(1);
            a1.setAname("Bharat");
            a1.setTech("Data Scientist");
            a1.setLaptop(Arrays.asList(l1,l2));

            Alien a2=new Alien();
            a2.setAid(2);
            a2.setAname("Bharati");
            a2.setTech("Software engineer");
            a2.setLaptop(Arrays.asList(l2));

            Alien a3=new Alien();
            a3.setAid(3);
            a3.setAname("raj");
            a3.setTech("Devops developer");
            a3.setLaptop(Arrays.asList(l1,l2));

            l1.setAlien(Arrays.asList(a1,a2));
            l2.setAlien(Arrays.asList(a2,a3));
            l3.setAlien(Arrays.asList(a2,a1));

            SessionFactory sf = new org.hibernate.cfg.Configuration()
                    .addAnnotatedClass(com.demo.Alien.class)
                    .addAnnotatedClass(com.demo.Laptop.class)
                    .configure()
                    .buildSessionFactory();
            Session session = sf.openSession();
            Transaction transaction = session.beginTransaction();
            session.persist(a1);
            session.persist(a2);
            session.persist(a3);
            session.persist(l1);
            session.persist(l2);
            session.persist(l3);
            transaction.commit();
            Alien a5=session.get(Alien.class,2);
            session.close();
            sf.close();
            System.out.println(a1);

        }
    }

