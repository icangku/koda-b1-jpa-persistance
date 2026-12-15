package com.koda.tiket.models;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

// public record Ticket(
//     @Positive(message = "ID must be greater than 0") long id,
//     @NotBlank(message = "Name must be present") String eventName,
//     @NotNull(message = "Price must be present") @DecimalMin(value = "0.0", inclusive = false, message = "Price <= 0s") BigDecimal price,
//     @Min(value = 0, message = "Stock must be greater than 0") int stock) {
// }

@Entity
@Getter
@Table(name = "tickets")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Ticket {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id")
  private Long id;

  @NotBlank(message = "Ticket name is required")
  @Size(max = 120)
  @Column(name = "name", nullable = false, length = 120)
  private String name;

  @NotNull
  @DecimalMin("0.1")
  @Digits(integer = 12, fraction = 2)
  @Column(name = "price", nullable = false, precision = 14, scale = 2)
  private BigDecimal price;

  @PositiveOrZero
  @Max(1_000_000)
  @Column(name = "stock", nullable = false)
  private int stock;

  @ManyToOne(fetch = FetchType.LAZY, optional = true)
  @JoinColumn(name = "category_id", nullable = false)
  private Category category;

  public void assignCategory(Category category) {
    this.category = category;
  }

  public Ticket(String name, BigDecimal price, int stock) {
    updateDetails(name, price, stock);
  }

  public void updateDetails(String name, BigDecimal price, int stock) {
    this.name = name;
    this.price = price;
    this.stock = stock;
  }
}