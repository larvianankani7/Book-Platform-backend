package com.bookplatform.bookplatform.controller;
import com.bookplatform.bookplatform.dto.ReviewRequest;
import com.bookplatform.bookplatform.dto.BookRequest;
import com.bookplatform.bookplatform.entity.Book;
import com.bookplatform.bookplatform.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Set;
import com.bookplatform.bookplatform.entity.Review;
import com.bookplatform.bookplatform.dto.ProgressRequest;
import com.bookplatform.bookplatform.entity.ReadingProgress;
@RestController
public class BookController {
    @Autowired
    private BookService bookService;

    @PostMapping("/books")
    public Book uploadBook(
            @RequestBody BookRequest request,
            Authentication authentication
    ) {

        Book book = new Book();

        book.setTitle(request.title);
        book.setAuthor(request.author);
        book.setDescription(request.description);
        book.setGenre(request.genre);
        book.setCoverImage(request.coverImage);
        book.setPdfFile(request.pdfFile);

        return bookService.uploadBook(
                book,
                authentication.getName()
        );
    }
    @GetMapping("/books")
    public List<Book> getAllBooks() {

        return bookService.getAllBooks();
    }
    @DeleteMapping("/books/{id}")
    public String deleteBook(
            @PathVariable Long id,
            Authentication authentication
    ) {

        bookService.deleteBook(
                id,
                authentication.getName()
        );

        return "Book Deleted Successfully";
    }
    @PutMapping("/books/{id}")
        public Book updateBook(

                @PathVariable Long id,

                @RequestBody BookRequest request,

                Authentication authentication
        ) {

        return bookService.updateBook(

                id,

                request,

                authentication.getName()
        );
        }
    @GetMapping("/my-books")
    public List<Book> getMyBooks(
            Authentication authentication
    ) {

        return bookService.getMyBooks(
                authentication.getName()
        );
    }
    @GetMapping("/books/{id}")
    public Book getBook(
            @PathVariable Long id
    ) {
        
        return bookService.getBookById(id);
    }
    @GetMapping("/books/search")
    public List<Book> searchBooks(
            @RequestParam String title
    ) {
        return bookService.searchBooks(title);
    }
    @GetMapping("/books/genre")
    public List<Book> getBooksByGenre(
            @RequestParam String genre
    ) {
        return bookService.getBooksByGenre(
                genre
        );
    }
    @PostMapping("/wishlist/{bookId}")
    public String addToWishlist(
            @PathVariable Long bookId,
            Authentication authentication
    ) {
        return bookService.addToWishlist(
                bookId,
                authentication.getName()
        );
    }
    @GetMapping("/wishlist")
    public Set<Book> getWishlist(
            Authentication authentication
    ) {

        return bookService.getWishlist(
                authentication.getName()
        );
    }
    @DeleteMapping("/wishlist/{bookId}")
    public String removeFromWishlist(
            @PathVariable Long bookId,
            Authentication authentication
    ) {

        return bookService.removeFromWishlist(
                bookId,
                authentication.getName()
        );
    }
    @PostMapping("/books/{id}/review")
    public String addReview(
            @PathVariable Long id,
            @RequestBody ReviewRequest request,
            Authentication authentication
    ) {

        return bookService.addReview(
                id,
                authentication.getName(),
                request.rating,
                request.comment
        );
    }
    @GetMapping("/books/{id}/reviews")
    public List<Review> getReviews(
            @PathVariable Long id
    ) {

        return bookService.getBookReviews(id);
    }
    @GetMapping("/books/{id}/rating")
    public Double getAverageRating(
            @PathVariable Long id
    ) {

        return bookService.getAverageRating(id);
    }
    @PutMapping("/reviews/{id}")
    public String updateReview(
        @PathVariable Long id,
        @RequestBody ReviewRequest request,
        Authentication authentication
    ) {

        return bookService.updateReview(
            id,
            authentication.getName(),
            request.rating,
            request.comment
        );
    }
    @DeleteMapping("/reviews/{id}")
    public String deleteReview(
        @PathVariable Long id,
        Authentication authentication
    ) {

        return bookService.deleteReview(
                id,
                authentication.getName()
        );
    }
    @GetMapping("/recommended-books")
    public List<Book> getRecommendedBooks(
        Authentication authentication
    ) {

        return bookService.getRecommendedBooks(
                authentication.getName()
        );
    }
    @PostMapping("/books/{id}/progress")
        public String saveProgress(
                @PathVariable Long id,
                @RequestBody ProgressRequest request,
                Authentication authentication
        ) {

        return bookService.saveProgress(
                id,
                authentication.getName(),
                request.progressPercentage
        );
        }
    @GetMapping("/my-progress")
        public List<ReadingProgress> getMyProgress(
                Authentication authentication
        ) {

        return bookService.getMyProgress(
                authentication.getName()
        );
        }
    @DeleteMapping("/admin/books/{id}")
        public String adminDeleteBook(
                @PathVariable Long id
        ) {

        return bookService.adminDeleteBook(id);
        }
    @GetMapping("/recent-books")
        public List<Book> getRecentBooks() {

        return bookService.getRecentBooks();
        }
    @GetMapping("/top-rated-books")
        public List<Book> getTopRatedBooks() {

        return bookService.getTopRatedBooks();
        }
}
