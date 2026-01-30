/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.baitap_2.service;

import com.mycompany.baitap_2.model.Book;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {
    private List<Book> listBooks = new ArrayList<>();

    public BookService() {
        // Khởi tạo dữ liệu mẫu
        listBooks.add(new Book(1, "Lập trình Java", "Nguyễn Văn A"));
        listBooks.add(new Book(2, "Spring Boot Microservices", "Trần Thị B"));
    }

    public List<Book> getAll() {
        return listBooks;
    }

    public Book getById(int id) {
        return listBooks.stream().filter(b -> b.getId() == id).findFirst().orElse(null);
    }

    public void add(Book book) {
        listBooks.add(book);
    }

    public void update(int id, Book updatedBook) {
        for (int i = 0; i < listBooks.size(); i++) {
            if (listBooks.get(i).getId() == id) {
                listBooks.set(i, updatedBook);
                return;
            }
        }
    }

    public void delete(int id) {
        listBooks.removeIf(b -> b.getId() == id);
    }
}