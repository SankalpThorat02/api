package com.sankalp.api.services;

import com.sankalp.api.models.Book;
import com.sankalp.api.repositories.BookRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookService {
   private final BookRepository bookRepository;
   public BookService(BookRepository bookRepository) {
       this.bookRepository = bookRepository;
   }

   public List<Book> fetchAllBooks() {
       return bookRepository.findAll();
   }
}
