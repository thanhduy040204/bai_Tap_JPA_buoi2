package comcybersoft.demojpa10.controller;

import comcybersoft.demojpa10.entity.Book;
import comcybersoft.demojpa10.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {
    @Autowired
    private BookService bookService;

    @GetMapping("/search")
    public List<Book> searchBooks(
            @RequestParam(required = false) String author,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice
    ) {
        if (author != null) {
            return bookService.searchByAuthor(author);
        } else if (minPrice != null && maxPrice != null) {
            return bookService.filterByPrice(minPrice, maxPrice);
        } else {
            throw new RuntimeException("Vui lòng truyền author hoặc minPrice & maxPrice");
        }
    }
}
