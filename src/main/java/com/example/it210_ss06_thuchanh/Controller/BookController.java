package com.example.it210_ss06_thuchanh.Controller;

import com.example.it210_ss06_thuchanh.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.List;

@Controller
public class BookController {
    private List<Book> books = new ArrayList<>();
    public BookController(){
        books.add(new Book(1,"Java Core","James Gosling",250000));
        books.add(new Book(2,"Spring Boot","Pivotal",350000));
        books.add(new Book(3,"Clean Code","Robet C.Martin",400000));
        books.add(new Book(4,"Python Basics","Guido",200000));
    }
    @GetMapping("/books")
    public String listBooks(Model model){
        model.addAttribute("books",books);
        model.addAttribute("title","danh sách sách");
        return "books";
    }
    @GetMapping("/books/{id}")
    public String bookDetail(@PathVariable int id, Model model) {
        Book found = null;
        for (Book b : books) {
            if (b.getId() == id) {
                found = b;
                break;
            }
        }

        model.addAttribute("book", found);
        model.addAttribute("title", "Chi tiết sách");
        return "book-detail";
    }

}
