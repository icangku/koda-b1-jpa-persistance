package com.koda.tiket.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.koda.tiket.dtos.AssignTicketCategoryRequest;
import com.koda.tiket.dtos.TicketCategoryResponse;
import com.koda.tiket.services.TicketCategoryService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/tickets/{id}/category")
@RequiredArgsConstructor
public class TicketCategoryController {
  private final TicketCategoryService service;

  @PutMapping
  public ResponseEntity<TicketCategoryResponse> assignCategory(
      @PathVariable("id") @Positive long id, @Valid @RequestBody AssignTicketCategoryRequest request) {
    var response = service.assignCategory(id, request.categoryId());

    return ResponseEntity.ok(response);
  }

  @GetMapping
  public ResponseEntity<TicketCategoryResponse> findCategory(@PathVariable("id") @Positive long id) {
    var response = service.findCategory(id);
    return ResponseEntity.ok(response);
  }

}