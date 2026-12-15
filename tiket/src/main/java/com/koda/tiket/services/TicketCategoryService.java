package com.koda.tiket.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.koda.tiket.common.aspect.TrackExecutionTime;
import com.koda.tiket.dtos.TicketCategoryResponse;
import com.koda.tiket.exception.CategoryNotFoundException;
import com.koda.tiket.exception.TicketNotFound;
import com.koda.tiket.interfaces.CategoryRepository;
import com.koda.tiket.interfaces.TicketRepository;
import com.koda.tiket.models.Category;
import com.koda.tiket.models.Ticket;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TicketCategoryService {
  private final TicketRepository ticketRepository;
  private final CategoryRepository categoryRepository;

  private Ticket requireTicket(long ticketId) {
    return ticketRepository.findById(ticketId).orElseThrow(() -> new TicketNotFound(ticketId));
  }

  private Category requireCategory(long categoryId) {
    return categoryRepository.findById(categoryId)
        .orElseThrow(() -> new CategoryNotFoundException(categoryId));
  }

  @TrackExecutionTime
  @Transactional
  public TicketCategoryResponse assignCategory(long ticketId, long categoryId) {
    Ticket ticket = requireTicket(ticketId);
    Category category = requireCategory(categoryId);
    ticket.assignCategory(category);
    return TicketCategoryResponse.from(ticket);
  }

  @TrackExecutionTime
  @Transactional(readOnly = true)
  public TicketCategoryResponse findCategory(long ticketId) {
    Ticket ticket = requireTicket(ticketId);
    return TicketCategoryResponse.from(ticket);
  }
}
