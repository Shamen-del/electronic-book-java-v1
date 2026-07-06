package com.example.demo.student;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentIdCardRepository extends JpaRepository<StudentIdCard, Long> {
    Optional<StudentIdCard> findByCardNumber(String cardNumber);


}