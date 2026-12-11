package com.koda.tiket.interfaces;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.koda.tiket.models.TicketAttachment;

public interface AttachmentRepository extends JpaRepository<TicketAttachment, UUID> {
  // boolean insertIfAbsent(TicketAttachment attachment);
  // Optional<TicketAttachment> findById(UUID id);
  Optional<TicketAttachment> findById(UUID fieldId);

  Optional<TicketAttachment> findByIdAndTicketId(UUID id, long ticketId);
}
