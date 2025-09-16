package comcybersoft.demojpa10.service;

import comcybersoft.demojpa10.entity.Book;
import comcybersoft.demojpa10.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    @Autowired
    private BookRepository bookRepository;

    public List<Book> searchByAuthor(String author) {
        return bookRepository.findByAuthorContainingIgnoreCase(author);
    }
    public List<Book> filterByPrice(double min, double max) {
        return bookRepository.findByPriceBetween(min, max);
    }
}
