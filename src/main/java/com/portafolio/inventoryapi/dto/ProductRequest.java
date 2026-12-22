package com.portafolio.inventoryapi.dto;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
public record ProductRequest(@NotBlank String sku,@NotBlank String name,String description,@NotNull @DecimalMin("0.00") BigDecimal price,@Min(0) int stock,@Min(0) int minimumStock) {}
