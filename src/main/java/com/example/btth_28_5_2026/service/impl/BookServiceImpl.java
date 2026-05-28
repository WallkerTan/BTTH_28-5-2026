package com.example.btth_28_5_2026.service.impl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;
import com.example.btth_28_5_2026.model.dto.request.BookDto;
import com.example.btth_28_5_2026.model.entity.Book;
import com.example.btth_28_5_2026.reposirory.BookRepo;
import com.example.btth_28_5_2026.service.BookService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {
    private final BookRepo repo;

    @Override
    public Page<Book> getBooks(Integer page, Integer pageSize) {
        try {
            Pageable pageable = PageRequest.of(page, pageSize);
            return repo.findAll(pageable);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
            // TODO: handle exception
        }
    }

    @Override
    public Book getBookById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public Boolean createBook(BookDto bookDto) {
        Book b = toEntity(bookDto);
        if (b == null)
            return false;
        return repo.save(b) != null;

    }

    @Override
    public Boolean updateBook(Long id, BookDto bookDto) {
        Book b = getBookById(id);
        if (b == null)
            return false;
        b.setAuthor(bookDto.getAuthor());
        b.setCategory(bookDto.getCategory());
        b.setQuantity(bookDto.getQuantity());
        b.setTitle(bookDto.getTitle());
        return repo.save(b) != null;
    }

    @Override
    public Boolean deleteBook(Long id) {
        Book b = getBookById(id);
        if (b == null)
            return false;
        repo.delete(b);
        return true;
    }

    @Override
    public Page<Book> searchBookByTitlePage(String title, Integer page, Integer pageSize,
            String sortBy, String sortType) {
        Sort.Direction direction =
                sortType.equalsIgnoreCase("asc") ? Direction.ASC : Direction.DESC;
        Sort sort = switch (sortBy.toLowerCase()) {
            case "title" -> Sort.by(direction, "title");
            case "author" -> Sort.by(direction, "author");
            case "category" -> Sort.by(direction, "category");
            case "quantity" -> Sort.by(direction, "quantity");
            default -> Sort.by(direction, "title");
        };
        Pageable pageable = PageRequest.of(page, pageSize, sort);
        return repo.searchBookByTitlePage(title, pageable);
    }

    private Book toEntity(BookDto bookDto) {
        if (bookDto == null)
            return null;
        return Book.builder().title(bookDto.getTitle()).author(bookDto.getAuthor())
                .category(bookDto.getCategory()).quantity(bookDto.getQuantity()).build();
    }

}
