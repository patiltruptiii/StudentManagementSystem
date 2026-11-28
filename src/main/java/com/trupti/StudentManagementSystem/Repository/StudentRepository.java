package com.trupti.StudentManagementSystem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.trupti.StudentManagementSystem.Entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {

}
