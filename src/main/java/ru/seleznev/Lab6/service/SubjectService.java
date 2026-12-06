package ru.seleznev.Lab6.service;

import org.springframework.stereotype.Service;
import ru.seleznev.Lab6.entity.Subject;
import java.util.List;

@Service
public interface SubjectService {
    List<Subject> getAllSubjects();
    Subject saveSubject(Subject subject);
    Subject getSubject(int id);
    boolean deleteSubject(int id);
}