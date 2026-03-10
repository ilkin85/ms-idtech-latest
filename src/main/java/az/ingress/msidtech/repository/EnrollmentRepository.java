package az.ingress.msidtech.repository;

import az.ingress.msidtech.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    @Query("""
           select e from Enrollment e
           join fetch e.student
           join fetch e.course
           where e.student.id = :studentId
           """)
    List<Enrollment> findByStudentDetailed(Long studentId);


    @Query("""
           select e from Enrollment e
           join fetch e.student
           join fetch e.course
           where e.course.id = :courseId
           """)
    List<Enrollment> findByCourseDetailed(Long courseId);


    boolean existsByStudentIdAndCourseId(Long studentId, Long courseId);
}