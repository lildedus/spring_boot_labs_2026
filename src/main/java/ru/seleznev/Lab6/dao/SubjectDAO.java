package ru.seleznev.Lab6.dao;

import org.springframework.stereotype.Repository;
import ru.seleznev.Lab6.entity.Subject;
import java.util.List;

@Repository
public interface SubjectDAO {
    List<Subject> getAllSubjects();
    Subject saveSubject(Subject subject);
    Subject getSubject(int id);
    boolean deleteSubject(int id);
}