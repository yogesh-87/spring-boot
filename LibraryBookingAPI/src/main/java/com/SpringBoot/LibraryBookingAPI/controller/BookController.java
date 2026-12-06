package com.SpringBoot.LibraryBookingAPI.controller;

import com.SpringBoot.LibraryBookingAPI.model.Book;
import com.SpringBoot.LibraryBookingAPI.service.BookingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/book")
public class BookController {

    private final BookingService service;

    public BookController(BookingService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Book> add(@RequestBody Book book) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.add(book));
    }

    @GetMapping
    public List<Book> getAllBooking(){
        return service.getAllBooking();
    }

//    @GetMapping("/{id}")
//    public Book getOne(@PathVariable int id) {
//        return service.findById(id);
//    }
}
