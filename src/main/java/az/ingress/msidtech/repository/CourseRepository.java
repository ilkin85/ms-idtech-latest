package az.ingress.msidtech.repository;

import az.ingress.msidtech.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    @Query("""
           select c from Course c
           left join fetch c.teacher
           where c.id = :id
           """)
    Optional<Course> findDetailedById(Long id);

}