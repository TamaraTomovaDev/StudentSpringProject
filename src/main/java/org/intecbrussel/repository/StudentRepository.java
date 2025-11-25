package org.intecbrussel.repository;

import org.intecbrussel.model.StudentModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository // Deze klasse praat met database
public interface StudentRepository extends JpaRepository<StudentModel, Long> {
    // Om sql te defineren die moet worden uigevoerd voor een S
    @Query("SELECT s FROM StudentModel s WHERE s.email=?1") // Hiermee schrijf je je eigen SQL
    Optional<StudentModel> findStudentModelByEmail(String email);
}