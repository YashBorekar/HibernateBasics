package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        User user1 = new User();
//        user1.setId(1);
        user1.setName("Nilesh");
        user1.setEmail("xyz@mail.com");
        user1.setCity("Canada");

        // Load properties from hibernate.properties file
        Configuration cfg = new Configuration();
        cfg.addAnnotatedClass(User.class);

        SessionFactory factory = cfg.buildSessionFactory();
        Session session1 = factory.openSession();
        session1.beginTransaction();
        session1.persist(user1);
        session1.getTransaction().commit();
        session1.close();
        factory.close();
    }
}
