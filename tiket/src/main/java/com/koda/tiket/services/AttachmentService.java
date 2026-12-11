package com.koda.tiket.services;

import java.io.IOException;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import com.koda.tiket.interfaces.AttachmentRepository;
import com.koda.tiket.models.TicketAttachment;
import com.koda.tiket.storage.service.FileStorageService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class AttachmentService {
  private final AttachmentRepository repository;
  private final FileStorageService storageService;

  @Transactional
  public TicketAttachment create(TicketAttachment attachment) {
    registerCompensation(attachment.getId());
    return repository.saveAndFlush(attachment);
  }

  @Transactional(readOnly = true)
  public Optional<TicketAttachment> find(UUID fieldId, long ticketId) {
    return repository.findByIdAndTicketId(fieldId, ticketId);
  }

  private void registerCompensation(UUID fileId) {
    TransactionSynchronizationManager.registerSynchronization(
        new TransactionSynchronization() {
          @Override
          public void afterCompletion(int status) {
            if (status == STATUS_ROLLED_BACK) {
              cleanupStoredFile(fileId);
            } else if (status == STATUS_UNKNOWN) {
              log.error("Unknown Attachment transaction status: fieldId={}", fileId);
            }
          }
        });
  }

  private void cleanupStoredFile(UUID fileId) {
    try {
      storageService.delete(fileId);
      log.warn("Attachment file removed after rollback: fileId={}", fileId);
    } catch (IOException | RuntimeException e) {
      log.error("Attachment compensation failed: fileId={}", fileId);
    }
  }
}
