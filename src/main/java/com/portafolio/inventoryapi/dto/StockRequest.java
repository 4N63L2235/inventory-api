package com.portafolio.inventoryapi.dto;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
public record StockRequest(@Min(1) int quantity) {}
