package com.example.hibernate;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class CRUDApp {
    public static void main(String[] args) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        Student s = new Student();
        s.setName("John");
        s.setCourse("CSE");
        session.save(s);
        tx.commit();
        List<Student> list = session.createQuery("from Student", Student.class).list();
        for (Student st : list) System.out.println(st.getId() + " " + st.getName() + " " + st.getCourse());
        session.close();
        HibernateUtil.getSessionFactory().close();
    }
}
