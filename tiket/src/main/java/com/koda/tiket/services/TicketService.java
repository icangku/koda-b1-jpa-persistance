package com.koda.tiket.services;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.koda.tiket.common.aspect.TrackExecutionTime;
import com.koda.tiket.config.TicketProperties;
import com.koda.tiket.exception.InvalidTicketRequestException;
import com.koda.tiket.exception.TicketRuleValidationException;
import com.koda.tiket.interfaces.TicketRepository;
import com.koda.tiket.models.Ticket;
import com.koda.tiket.models.TicketPage;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TicketService {
  private final TicketRepository repository;
  private final TicketProperties properties;

  public Optional<Ticket> findByIdViaSelfInvocation(long id) {
    return this.findById(id);
  }

  @TrackExecutionTime
  @Transactional(readOnly = true)
  public Optional<Ticket> findById(long id) {
    validateId(id);
    return repository.findById(id);
  }

  @TrackExecutionTime
  @Transactional(readOnly = true)
  public TicketPage findPage(Long afterId, int size) {
    if (afterId < 0) {
      throw new InvalidTicketRequestException("Tidak boleh negativ");
    }

    if (size < 1 || size > properties.maxPageSize()) {
      throw new InvalidTicketRequestException("Page size must be between 1 and 100");
    }

    // tambahkan
    var pageable = PageRequest.of(0, size + 1);

    List<Ticket> results = repository.findByIdGreaterThanOrderByIdAsc(afterId, pageable);

    boolean hasMore = results.size() > size;
    List<Ticket> items = hasMore
        ? results.subList(0, size)
        : results;

    Long nextCursor = hasMore
        ? items.getLast().getId()
        : null;

    return new TicketPage(items, nextCursor);
  }

  // CREATE
  @TrackExecutionTime
  @Transactional
  public Ticket create(String name, BigDecimal price, int stock) {
    validatePrice(price);

    Ticket ticket = new Ticket(normalizeName(name), price, stock);

    return repository.save(ticket);
  }

  private void validatePrice(BigDecimal price) {
    if (price == null || price.compareTo(properties.minPrice()) < 0) {
      throw new TicketRuleValidationException("Minimum ticket price is IDR 1000");
    }
  }

  // UPDATE
  @TrackExecutionTime
  @Transactional
  public Optional<Ticket> update(
      long id, String name, BigDecimal price, int stock) {
    validateId(id);
    validatePrice(price);

    return repository.findById(id)
        .map(ticket -> {
          ticket.updateDetails(
              normalizeName(name), price, stock);
          return repository.save(ticket);
        });
  }

  // DELETE
  @TrackExecutionTime
  @Transactional
  public boolean deleteById(long id) {
    validateId(id);
    return repository.findById(id)
        .map(ticket -> {
          repository.delete(ticket);
          return true;
        }).orElse(false);
  }

  private String normalizeName(String name) {
    return name == null
        ? null
        : name.strip();
  }

  private void validateId(long id) {
    if (id <= 0) {
      throw new InvalidTicketRequestException("Ticket ID <= 0");
    }
  }
}
