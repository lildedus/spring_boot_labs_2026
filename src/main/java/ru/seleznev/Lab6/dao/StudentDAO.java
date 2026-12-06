package ru.seleznev.Lab6.dao;

import org.springframework.stereotype.Repository;
import ru.seleznev.Lab6.entity.Student;
import java.util.List;

@Repository
public interface StudentDAO {
    List<Student> getAllStudents();
    Student saveStudent(Student student);
    Student getStudent(int id);
    boolean deleteStudent(int id);
}