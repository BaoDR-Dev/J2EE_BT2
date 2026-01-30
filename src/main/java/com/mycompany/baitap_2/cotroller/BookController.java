/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.baitap_2.cotroller;

import com.mycompany.baitap_2.model.Book;
import com.mycompany.baitap_2.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping
    public List<Book> listAll() {
        return bookService.getAll();
    }

    @GetMapping("/{id}")
    public Book getOne(@PathVariable int id) {
        return bookService.getById(id);
    }

    @PostMapping
    public String create(@RequestBody Book book) {
        bookService.add(book);
        return "Thêm thành công!";
    }

    @PutMapping("/{id}")
    public String update(@PathVariable int id, @RequestBody Book book) {
        bookService.update(id, book);
        return "Cập nhật thành công!";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        bookService.delete(id);
        return "Xóa thành công ID: " + id;
    }
}