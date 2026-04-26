package az.nijat.rg_student.service;

import az.nijat.rg_student.dto.StudentDto;
import az.nijat.rg_student.mapper.StudentMapper;
import az.nijat.rg_student.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository repository;
    private final StudentMapper mapper;

    public List<StudentDto> getStudents(Integer age) {

        return repository.findByAgeGreaterThan(age)
                .stream()
                .map(mapper::mapToDto)
                .toList();
    }

}
