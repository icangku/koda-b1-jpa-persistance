package com.koda.tiket.interfaces;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.koda.tiket.models.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
  // Optional<Ticket> findById(long id);

  // List<Ticket> findAfter(long afterId, int limit);

  // Ticket create(String name, BigDecimal price, int stock);

  // boolean insertIfAbsent(Ticket ticket);

  // Optional<Ticket> update(Ticket ticket);

  // boolean deleteById(long id);

  List<Ticket> findByIdGreaterThanOrderByIdAsc(Long afterId, Pageable pageable);
}
