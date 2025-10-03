package com.example.demo.repo;




import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.BookEntity;

@Repository
public interface BookRepo extends JpaRepository<BookEntity, Integer> {
}

