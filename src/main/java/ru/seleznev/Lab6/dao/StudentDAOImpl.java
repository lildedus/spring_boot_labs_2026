package ru.seleznev.Lab6.dao;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import ru.seleznev.Lab6.entity.Student;
import java.util.List;
@Slf4j
@Repository
public class StudentDAOImpl implements StudentDAO {
    @Autowired
    private EntityManager entityManager;
    @Override
    public List<Student> getAllStudents() {
        Query query = entityManager.createQuery("from Student");
        List<Student> list = query.getResultList();
        log.info("getAllStudents: " + list);
        return list;
    }
    @Override
    public Student saveStudent(Student student) {
        return entityManager.merge(student);
    }
    @Override
    public Student getStudent(int id) {
        return entityManager.find(Student.class, id);
    }
    @Override
    public boolean deleteStudent(int id) {
        Query query = entityManager.createQuery("delete from Student where id = :studentId");
        query.setParameter("studentId", id);
        int count = query.executeUpdate();
        return count > 0;
    }
}