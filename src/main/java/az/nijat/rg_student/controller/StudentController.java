package az.nijat.rg_student.controller;

import az.nijat.rg_student.dto.StudentDto;
import az.nijat.rg_student.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/students")
public class StudentController {

    private final StudentService service;

    @GetMapping("/greaterThan/{age}")
    public List<StudentDto> getByByAgeGreaterThan(@PathVariable Integer age) {
        return service.getStudents(age);
    }
}
