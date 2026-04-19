package com.example.librarymanagement.controller;

import com.example.librarymanagement.model.Book;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/library")
public class LibraryController {

    // In-memory storage
    private List<Book> bookList = new ArrayList<>(
            Arrays.asList(
                    new Book(1,"Java Programming","James Gosling",500),
                    new Book(2,"Spring Boot Guide","Rod Johnson",650)
            )
    );

    // 1️⃣ Welcome message
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Online Library System";
    }

    // 2️⃣ Total books count
    @GetMapping("/count")
    public int countBooks() {
        return bookList.size();
    }

    // 3️⃣ Sample price
    @GetMapping("/price")
    public double getPrice() {
        return 499.99;
    }

    // 4️⃣ List of book titles
    @GetMapping("/books")
    public List<String> getBookTitles() {

        List<String> titles = new ArrayList<>();

        for(Book book : bookList){
            titles.add(book.getTitle());
        }

        return titles;
    }

    // 5️⃣ Get book by ID
    @GetMapping("/books/{id}")
    public Book getBookById(@PathVariable int id){

        for(Book book : bookList){
            if(book.getId() == id){
                return book;
            }
        }

        return null;
    }

    // 6️⃣ Search book using request param
    @GetMapping("/search")
    public String searchBook(@RequestParam String title){
        return "Searching for book with title: " + title;
    }

    // 7️⃣ Author path variable
    @GetMapping("/author/{name}")
    public String getAuthor(@PathVariable String name){
        return "Books written by Author: " + name;
    }

    // 8️⃣ Add book (POST)
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book){

        bookList.add(book);

        return "Book added successfully!";
    }

    // 9️⃣ View all books
    @GetMapping("/viewbooks")
    public List<Book> viewBooks(){
        return bookList;
    }
}