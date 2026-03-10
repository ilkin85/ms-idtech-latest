package az.ingress.msidtech.repository;

import az.ingress.msidtech.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    @Query("""
           select s from Student s
           left join fetch s.enrollments e
           left join fetch e.course
           where s.id = :id
           """)
    Optional<Student> findDetailedById(Long id);
    List<Student> findAllByBirthDate(LocalDate birthDate);

}
