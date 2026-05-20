package com.example.it211_ss6_miniprojcet.repository;

import com.example.it211_ss6_miniprojcet.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    List<com.example.it211_ss6_miniprojcet.entity.Student> findAll();
}