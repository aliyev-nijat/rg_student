package az.nijat.rg_student.mapper;

import az.nijat.rg_student.dto.CourseDto;
import az.nijat.rg_student.dto.StudentDto;
import az.nijat.rg_student.entity.StudentEntity;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {

    public StudentDto mapToDto(StudentEntity source) {
        return StudentDto.builder()
                .name(source.getName())
                .surname(source.getSurname())
                .father(source.getFather())
                .gender(source.getGender())
                .age(source.getAge())
                .courses(source.getCourses()
                        .stream()
                        .map(entity -> CourseDto.builder()
                                .title(entity.getTitle())
                                .build())
                        .toList()
                )
                .build();
    }
}
