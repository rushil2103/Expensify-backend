package com.portfolio.expensetracker.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class TransactionDto {
    private Long id;
    
    @NotNull
    private Long categoryId;
    
    private String categoryName;
    
    @NotNull
    private BigDecimal amount;
    
    @NotNull
    private LocalDate date;
    
    private String description;
    
    @NotBlank
    private String type; // INCOME or EXPENSE
}
