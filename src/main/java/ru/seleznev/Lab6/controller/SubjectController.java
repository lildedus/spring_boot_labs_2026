package ru.seleznev.Lab6.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.seleznev.Lab6.entity.ApiResponse;
import ru.seleznev.Lab6.entity.Subject;
import ru.seleznev.Lab6.service.SubjectService;
import java.util.List;

@RestController
@RequestMapping("/api")
public class SubjectController {

    @Autowired
    private SubjectService subjectService;

    @GetMapping("/subjects")
    public ResponseEntity<ApiResponse<List<Subject>>> getAllSubjects() {
        List<Subject> list = subjectService.getAllSubjects();
        return ResponseEntity.ok(new ApiResponse<>(true, "Список дисциплин получен", list));
    }

    @GetMapping("/subjects/{id}")
    public ResponseEntity<ApiResponse<Subject>> getSubject(@PathVariable("id") int id) {
        Subject subject = subjectService.getSubject(id);
        if (subject == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false,
                            "Дисциплина с id=" + id + " не найдена", null));
        }
        return ResponseEntity.ok(new ApiResponse<>(true,
                "Дисциплина найдена", subject));
    }

    @PostMapping("/subjects")
    public ResponseEntity<ApiResponse<Subject>> saveSubject(@RequestBody Subject subject) {
        try {
            Subject saved = subjectService.saveSubject(subject);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse<>(true,
                            "Дисциплина успешно добавлена", saved));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse<>(false,
                            "Ошибка при добавлении дисциплины: " + e.getMessage(), null));
        }
    }

    @PutMapping("/subjects")
    public ResponseEntity<ApiResponse<Subject>> updateSubject(@RequestBody Subject subject) {
        Subject existing = subjectService.getSubject(subject.getId());
        if (existing == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false,
                            "Не удалось обновить: дисциплина с id=" + subject.getId() +
                                    " не найдена", null));
        }
        Subject updated = subjectService.saveSubject(subject);
        return ResponseEntity.ok(new ApiResponse<>(true,
                "Дисциплина успешно обновлена", updated));
    }

    @DeleteMapping("/subjects/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteSubject(@PathVariable("id") int id) {
        boolean isDeleted = subjectService.deleteSubject(id);
        if (!isDeleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false,
                            "Не удалось удалить: дисциплина с id=" + id + " не найдена", null));
        }
        return ResponseEntity.ok(new ApiResponse<>(true,
                "Дисциплина с id=" + id + " успешно удалена", null));
    }
}