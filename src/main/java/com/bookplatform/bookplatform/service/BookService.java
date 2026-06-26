package com.bookplatform.bookplatform.service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

import com.bookplatform.bookplatform.dto.BookRequest;
import com.bookplatform.bookplatform.entity.Book;
import com.bookplatform.bookplatform.entity.User;
import com.bookplatform.bookplatform.repository.BookRepository;
import com.bookplatform.bookplatform.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bookplatform.bookplatform.entity.Review;
import com.bookplatform.bookplatform.repository.ReviewRepository;
import com.bookplatform.bookplatform.entity.ReadingProgress;
import com.bookplatform.bookplatform.repository.ReadingProgressRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.PageRequest;
@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ReviewRepository reviewRepository;
    
    @Autowired
    private ReadingProgressRepository readingProgressRepository;

    public Book uploadBook(Book book, String email) {

        User user =
                userRepository.findByEmail(email);

        book.setUser(user);
        book.setCreatedAt(LocalDateTime.now());

        return bookRepository.save(book);
    }
    public List<Book> getAllBooks() {

        return bookRepository.findAll();
    }
    
    public void deleteBook(Long bookId, String email) {

    Book book =
            bookRepository.findById(bookId)
                    .orElseThrow();

    if(!book.getUser().getEmail().equals(email)) {

        throw new RuntimeException(
                "You can only delete your own books"
        );
    }

    List<User> users =
            userRepository.findAll();

    for(User user : users) {

        user.getWishlist().remove(book);

    }

    userRepository.saveAll(users);

    bookRepository.delete(book);
}
    public List<Book> getMyBooks(String email) {

        User user =
                userRepository.findByEmail(email);

        return bookRepository.findByUser(user);
    }
    public Book getBookById(Long id) {

        return bookRepository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException(
                                "Book not found"
                        )
                );
    }
    public List<Book> searchBooks(
        String title
    ) {

        return bookRepository
                .findByTitleContainingIgnoreCase(
                        title
                );
    }
    public List<Book> getBooksByGenre(
        String genre
    ) {

        return bookRepository
                .findByGenreIgnoreCase(
                        genre
                );
    }
    public String addToWishlist(
        Long bookId,
        String email
    ) {

        User user =
                userRepository.findByEmail(email);

        Book book =
                bookRepository.findById(bookId)
                        .orElseThrow();

        user.getWishlist().add(book);

        userRepository.save(user);

        return "Book added to wishlist";
    }
    public Set<Book> getWishlist(String email) {

        User user =
                userRepository.findByEmail(email);

        return user.getWishlist();
    }
    public String removeFromWishlist(
        Long bookId,
        String email
    ) {

        User user =
                userRepository.findByEmail(email);

        Book book =
                bookRepository.findById(bookId)
                        .orElseThrow();

        user.getWishlist().remove(book);

        userRepository.save(user);

        return "Book removed from wishlist";
    }
    public String addReview(
        Long bookId,
        String email,
        Integer rating,
        String comment
    ) {

        User user =
                userRepository.findByEmail(email);

        Book book =
                bookRepository.findById(bookId)
                        .orElseThrow();

        Review review = new Review();

        review.setRating(rating);
        review.setComment(comment);
        review.setUser(user);
        review.setBook(book);

        reviewRepository.save(review);

        return "Review Added Successfully";
    }
    public List<Review> getBookReviews(Long bookId) {

        Book book =
                bookRepository.findById(bookId)
                        .orElseThrow();

        return reviewRepository.findByBook(book);
    }
    public Double getAverageRating(Long bookId) {

        Book book =
                bookRepository.findById(bookId)
                        .orElseThrow();

        List<Review> reviews =
                reviewRepository.findByBook(book);

        if(reviews.isEmpty()) {
            return 0.0;
        }

        double total = 0;

        for(Review review : reviews) {
            total += review.getRating();
        }

        return total / reviews.size();
    }
    public String updateReview(
        Long reviewId,
        String email,
        Integer rating,
        String comment
    ) {

        Review review =
                reviewRepository
                        .findByIdAndUserEmail(
                                reviewId,
                                email
                        )
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Review not found or not yours"
                                )
                        );

        review.setRating(rating);
        review.setComment(comment);

        reviewRepository.save(review);

        return "Review Updated Successfully";
    }
    public String deleteReview(
        Long reviewId,
        String email
    ) {

        Review review =
                reviewRepository
                        .findByIdAndUserEmail(
                                reviewId,
                                email
                        )
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Review not found or not yours"
                                )
                        );

        reviewRepository.delete(review);

        return "Review Deleted Successfully";
    }
    public List<Book> getRecommendedBooks(
    String email
) {

    System.out.println(
            "EMAIL = " + email
    );

    User user =
            userRepository.findByEmail(email);

    System.out.println(
            "USER = " + user
    );

    System.out.println(
            "FAV GENRE = "
            + user.getFavoriteGenre()
    );

    List<Book> books =
            bookRepository.findByGenreIgnoreCase(
                    user.getFavoriteGenre()
            );

    System.out.println(
            "BOOKS FOUND = "
            + books.size()
    );

    return books;
}
    public String saveProgress(
        Long bookId,
        String email,
        Integer progressPercentage
    ) {

        User user =
                userRepository.findByEmail(email);

        Book book =
                bookRepository.findById(bookId)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Book not found"
                                )
                        );

        ReadingProgress progress =
                readingProgressRepository
                        .findByUserEmailAndBookId(
                                email,
                                bookId
                        );

        if(progress == null) {

            progress = new ReadingProgress();

            progress.setUser(user);
            progress.setBook(book);
        }

        progress.setProgressPercentage(
                progressPercentage
        );

        readingProgressRepository.save(progress);

        return "Progress Updated Successfully";
    }
    public List<ReadingProgress> getMyProgress(
        String email
    ) {

        return readingProgressRepository
                .findByUserEmail(email);
    }
    @Transactional
    public String adminDeleteBook(Long bookId) {

        Book book = bookRepository.findById(bookId)
                .orElseThrow(
                        () -> new RuntimeException(
                                "Book not found"
                        )
                );

        // Remove book from all wishlists

        List<User> users = userRepository.findAll();

        for(User user : users) {

            user.getWishlist().remove(book);

            userRepository.save(user);
        }

        // Delete reviews
        reviewRepository.deleteByBook(book);

        // Delete reading progress
        readingProgressRepository.deleteByBookId(bookId);

        // Delete book
        bookRepository.delete(book);

        return "Book Deleted By Admin";
    }
    public List<Book> getRecentBooks() {

        return bookRepository
                .findAllByOrderByCreatedAtDesc(
                        PageRequest.of(0, 5)
                );
        }
    public List<Book> getTopRatedBooks() {

        List<Book> books = bookRepository.findAll();

        books.sort((b1, b2) -> {

                Double rating1 = getAverageRating(b1.getId());
                Double rating2 = getAverageRating(b2.getId());

                return rating2.compareTo(rating1);
        });

        return books;
        }
        public Book updateBook(

        Long id,

        BookRequest request,

        String email
) {

    Book book =
            bookRepository
                    .findById(id)
                    .orElseThrow();

    if (
            !book.getUser()
                    .getEmail()
                    .equals(email)
    ) {

        throw new RuntimeException(
                "Not Your Book"
        );
    }

    book.setTitle(
            request.title
    );

    book.setAuthor(
            request.author
    );

    book.setDescription(
            request.description
    );

    book.setGenre(
            request.genre
    );

    book.setCoverImage(
            request.coverImage
    );

    return bookRepository.save(book);
}
        
}
