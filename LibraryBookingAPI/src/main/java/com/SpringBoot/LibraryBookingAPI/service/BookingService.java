package com.SpringBoot.LibraryBookingAPI.service;

import com.SpringBoot.LibraryBookingAPI.exception.BookNotFoundException;
import com.SpringBoot.LibraryBookingAPI.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class BookingService {
    private final Map<Integer, Book> books = new HashMap<>();
    private int nextId = 1;
    public Book add(Book book){
        book.setId(nextId++);
        book.setAvailable(true);
        books.put(book.getId(),book);
        return book;
    }

//    public Book findById(int id){
//        Book book = books.get(id);
//        if(book == null){
//            throw new BookNotFoundException("Book Not Found");
//        }
//        return book;
//    }

    public List<Book> getAllBooking(){
        return new ArrayList<>(books.values());
    }
}
