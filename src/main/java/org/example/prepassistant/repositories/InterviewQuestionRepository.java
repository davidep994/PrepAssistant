package org.example.prepassistant.repositories;

import org.example.prepassistant.entities.InterviewQuestion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InterviewQuestionRepository extends JpaRepository<InterviewQuestion, Long> {
    // JpaRepository ya incluye: save(), findAll(), findById(), delete(), etc.
}