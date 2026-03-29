package com.klu;
import com.klu.dao.StudentDAO;
import com.klu.entity.Student;

public class MainApp {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        Student s1 = new Student("veerraju", "Vijayawada");
        dao.saveStudent(s1);

        Student s2 = new Student("rama", "Guntur");
        dao.saveStudent(s2);
    }
}