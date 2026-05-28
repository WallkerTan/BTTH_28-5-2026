package com.example.btth_28_5_2026.reposirory;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.btth_28_5_2026.model.entity.Book;

@Repository
public interface BookRepo extends JpaRepository<Book, Long> {
    Page<Book> searchBookByTitlePage(String title, Pageable pageable);
}
