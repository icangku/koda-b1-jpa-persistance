package com.koda.tiket.services;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.test.context.ActiveProfiles;

import com.koda.tiket.interfaces.AttachmentRepository;
import com.koda.tiket.models.TicketAttachment;
import com.koda.tiket.storage.service.FileStorageService;

@SpringBootTest
@ActiveProfiles("dev")
class AttachmentTransactionTest {

  @TempDir
  Path temporaryDirectory;

  @Autowired
  private FileStorageService tStorageService;

  @Autowired
  private AttachmentMetadataService metadataService;

  @Autowired
  private AttachmentRepository repository;

  @Test
  void shouldRemoveFileWhenMetadataTransactionRollsback() throws IOException {
    UUID fileId = UUID.randomUUID();
    Path stagedFile = temporaryDirectory.resolve("test.bin");
    Files.writeString(stagedFile, "Attachment rollback test");

    long size = Files.size(stagedFile);
    tStorageService.store(fileId, stagedFile);

    try {
      TicketAttachment attachment = new TicketAttachment(fileId, -1L, "test.bin", "application/octet-stream", size,
          Instant.now());
      assertThrows(DataIntegrityViolationException.class, () -> metadataService.create(attachment));
      assertFalse(repository.existsById(fileId));
      assertThrows(IOException.class, () -> tStorageService.load(fileId));
    } finally {
      tStorageService.delete(fileId);
    }
  }
}
