package com.example.btth_28_5_2026.service;

import org.springframework.data.domain.Page;
import com.example.btth_28_5_2026.model.dto.request.BookDto;
import com.example.btth_28_5_2026.model.entity.Book;

public interface BookService {
    // lấy+phân trang
    Page<Book> getBooks(Integer page, Integer pageSize);

    // lấy theo id
    Book getBookById(Long id);

    // thêm
    Boolean createBook(BookDto bookDto);

    // sửa
    Boolean updateBook(Long id, BookDto bookDto);

    // xóa
    Boolean deleteBook(Long id);

    // search+phân trang+sort
    Page<Book> searchBookByTitlePage(String title, Integer page,
            Integer pageSize, String sortBy, String sortType);
}
