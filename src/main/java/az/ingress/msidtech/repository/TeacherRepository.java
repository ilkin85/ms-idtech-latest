package az.ingress.msidtech.repository;

import az.ingress.msidtech.entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Long> {

    @Query("""
           select t from Teacher t
           left join fetch t.courses
           where t.id = :id
           """)
    Optional<Teacher> findDetailedById(Long id);
    List<Teacher> findAllByBirthDate(LocalDate birthDate);
}