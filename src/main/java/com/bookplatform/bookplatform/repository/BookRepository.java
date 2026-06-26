package com.bookplatform.bookplatform.repository;

import com.bookplatform.bookplatform.entity.Book;
import com.bookplatform.bookplatform.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface BookRepository
        extends JpaRepository<Book, Long> {

    List<Book> findByUser(User user);
    List<Book> findByTitleContainingIgnoreCase(String title);
    List<Book> findByGenreIgnoreCase(String genre);
    List<Book> findByGenre(String genre);
    List<Book> findAllByOrderByIdDesc();
    List<Book> findAllByOrderByCreatedAtDesc(Pageable pageable);
    @Query("""
        SELECT r.book
        FROM Review r
        GROUP BY r.book
        ORDER BY AVG(r.rating) DESC
        """)
    List<Book> findTopRatedBooks(Pageable pageable);
}
