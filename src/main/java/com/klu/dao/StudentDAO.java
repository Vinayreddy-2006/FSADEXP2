package com.klu.dao;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.klu.entity.Student;
import com.klu.util.HibernateUtil;

public class StudentDAO {

    public void saveStudent(Student s) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(s);
            tx.commit();
            System.out.println("✅ Student inserted successfully!");
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public List<Student> getAllStudents() {
        try (Session session = HibernateUtil.getFactory().openSession()) {
            return session.createQuery("from Student", Student.class).list();
        }
    }
}