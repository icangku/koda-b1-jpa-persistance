package com.koda.tiket.interfaces;

import org.springframework.data.jpa.repository.JpaRepository;

import com.koda.tiket.models.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {

}
