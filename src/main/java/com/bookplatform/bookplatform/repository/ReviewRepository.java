package com.bookplatform.bookplatform.repository;

import com.bookplatform.bookplatform.entity.Review;
import com.bookplatform.bookplatform.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findByBook(Book book);
    Optional<Review> findByIdAndUserEmail(
        Long id,
        String email
    );
    void deleteByBook(Book book);
}
