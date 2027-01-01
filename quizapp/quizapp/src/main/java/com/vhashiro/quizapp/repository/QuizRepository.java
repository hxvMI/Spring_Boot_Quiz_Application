package com.vhashiro.quizapp.repository;

import com.vhashiro.quizapp.entity.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/** Provides persistence operations for quiz entities. */
@Repository
public interface QuizRepository extends JpaRepository<Quiz, Integer> {
}
