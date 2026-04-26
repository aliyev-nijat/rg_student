package az.nijat.rg_student.dto;

import az.nijat.rg_student.entity.CourseEntity;
import az.nijat.rg_student.enums.Gender;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Builder
@Getter
public class StudentDto {

    private String name;
    private String surname;
    private String father;

    private Gender gender;

    private List<CourseDto> courses;
    private Integer age;
}
