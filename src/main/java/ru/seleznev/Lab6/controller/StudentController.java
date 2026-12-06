package ru.seleznev.Lab6.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.seleznev.Lab6.entity.ApiResponse;
import ru.seleznev.Lab6.entity.Student;
import ru.seleznev.Lab6.service.StudentService;
import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/students")
    public ResponseEntity<ApiResponse<List<Student>>> getAllStudents() {
        List<Student> list = studentService.getAllStudents();
        return ResponseEntity.ok(new ApiResponse<>(true, "Список студентов получен", list));
    }

    @GetMapping("/students/{id}")
    public ResponseEntity<ApiResponse<Student>> getStudent(@PathVariable("id") int id) {
        Student student = studentService.getStudent(id);
        if (student == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Студент с id=" + id + " не найден", null));
        }
        return ResponseEntity.ok(new ApiResponse<>(true, "Студент найден", student));
    }

    @PostMapping("/students")
    public ResponseEntity<ApiResponse<Student>> saveStudent(@RequestBody Student student) {
        try {
            Student saved = studentService.saveStudent(student);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse<>(true, "Студент успешно добавлен", saved));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse<>(false, "Ошибка при добавлении студента: " + e.getMessage(), null));
        }
    }

    @PutMapping("/students")
    public ResponseEntity<ApiResponse<Student>> updateStudent(@RequestBody Student student) {
        Student existing = studentService.getStudent(student.getId());
        if (existing == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false,
                            "Не удалось обновить: студент с id=" + student.getId() + " не найден",
                            null));
        }
        Student updated = studentService.saveStudent(student);
        return ResponseEntity.ok(new ApiResponse<>(true,
                "Данные студента успешно обновлены", updated));
    }

    @DeleteMapping("/students/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteStudent(@PathVariable("id") int id) {
        boolean isDeleted = studentService.deleteStudent(id);
        if (!isDeleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false,
                            "Не удалось удалить: студент с id=" + id + " не найден",
                            null));
        }
        return ResponseEntity.ok(new ApiResponse<>(true,
                "Студент с id=" + id + " успешно удален",
                null));
    }
}