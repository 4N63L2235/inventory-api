package com.portafolio.inventoryapi.dto;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
public record ProductResponse(Long id,String sku,String name,String description,BigDecimal price,int stock,int minimumStock,boolean lowStock) {}
