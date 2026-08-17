package com.example.SpringBootCRUDOperation.Repository;

import com.example.SpringBootCRUDOperation.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    
}
