package com.bookplatform.bookplatform.repository;

import com.bookplatform.bookplatform.entity.ReadingProgress;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReadingProgressRepository
        extends JpaRepository<ReadingProgress, Long> {

    List<ReadingProgress> findByUserEmail(
            String email
    );

    ReadingProgress findByUserEmailAndBookId(
            String email,
            Long bookId
    );
     void deleteByBookId(Long bookId);
}
