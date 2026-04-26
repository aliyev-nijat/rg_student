package az.nijat.rg_student.repository;

import az.nijat.rg_student.entity.StudentEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<StudentEntity, Long> {

    @EntityGraph("Student.courses")
    List<StudentEntity> findByAgeGreaterThan(Integer age);
}
