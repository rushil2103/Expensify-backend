package com.portfolio.expensetracker.service;

import com.portfolio.expensetracker.dto.DashboardSummaryDto;
import com.portfolio.expensetracker.dto.TransactionDto;
import com.portfolio.expensetracker.exception.BadRequestException;
import com.portfolio.expensetracker.exception.ResourceNotFoundException;
import com.portfolio.expensetracker.model.Category;
import com.portfolio.expensetracker.model.Transaction;
import com.portfolio.expensetracker.model.User;
import com.portfolio.expensetracker.repository.CategoryRepository;
import com.portfolio.expensetracker.repository.TransactionRepository;
import com.portfolio.expensetracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    public TransactionDto createTransaction(Long userId, TransactionDto dto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
                
        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        if (!category.getType().equalsIgnoreCase(dto.getType())) {
            throw new BadRequestException("Category type does not match transaction type");
        }

        Transaction transaction = Transaction.builder()
                .user(user)
                .category(category)
                .amount(dto.getAmount())
                .date(dto.getDate())
                .description(dto.getDescription())
                .type(dto.getType().toUpperCase())
                .build();

        Transaction savedTransaction = transactionRepository.save(transaction);
        return mapToDto(savedTransaction);
    }

    public List<TransactionDto> getUserTransactions(Long userId) {
        return transactionRepository.findByUserIdOrderByDateDesc(userId).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public TransactionDto updateTransaction(Long userId, Long transactionId, TransactionDto dto) {
        Transaction transaction = transactionRepository.findById(transactionId)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction not found"));

        if (!transaction.getUser().getId().equals(userId)) {
            throw new BadRequestException("You can only update your own transactions");
        }

        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        transaction.setCategory(category);
        transaction.setAmount(dto.getAmount());
        transaction.setDate(dto.getDate());
        transaction.setDescription(dto.getDescription());
        transaction.setType(dto.getType().toUpperCase());

        Transaction updatedTransaction = transactionRepository.save(transaction);
        return mapToDto(updatedTransaction);
    }

    public void deleteTransaction(Long userId, Long transactionId) {
        Transaction transaction = transactionRepository.findById(transactionId)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction not found"));

        if (!transaction.getUser().getId().equals(userId)) {
            throw new BadRequestException("You can only delete your own transactions");
        }

        transactionRepository.delete(transaction);
    }
    
    public DashboardSummaryDto getDashboardSummary(Long userId) {
        BigDecimal totalIncome = transactionRepository.sumAmountByUserIdAndType(userId, "INCOME");
        if (totalIncome == null) totalIncome = BigDecimal.ZERO;
        
        BigDecimal totalExpenses = transactionRepository.sumAmountByUserIdAndType(userId, "EXPENSE");
        if (totalExpenses == null) totalExpenses = BigDecimal.ZERO;
        
        BigDecimal currentBalance = totalIncome.subtract(totalExpenses);
        
        List<TransactionDto> recentTransactions = transactionRepository.findByUserIdOrderByDateDesc(userId).stream()
                .limit(5)
                .map(this::mapToDto)
                .collect(Collectors.toList());
                
        return DashboardSummaryDto.builder()
                .totalIncome(totalIncome)
                .totalExpenses(totalExpenses)
                .currentBalance(currentBalance)
                .recentTransactions(recentTransactions)
                .build();
    }

    private TransactionDto mapToDto(Transaction transaction) {
        TransactionDto dto = new TransactionDto();
        dto.setId(transaction.getId());
        dto.setCategoryId(transaction.getCategory().getId());
        dto.setCategoryName(transaction.getCategory().getName());
        dto.setAmount(transaction.getAmount());
        dto.setDate(transaction.getDate());
        dto.setDescription(transaction.getDescription());
        dto.setType(transaction.getType());
        return dto;
    }
}
