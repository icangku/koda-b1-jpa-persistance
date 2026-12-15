package com.koda.tiket.dtos;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record AssignTicketCategoryRequest(
    @NotNull(message = "Category ID is required") @Positive(message = "Category ID must be positive") Long categoryId) {

}
