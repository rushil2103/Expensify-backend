package com.portfolio.expensetracker.config;

import com.portfolio.expensetracker.model.Category;
import com.portfolio.expensetracker.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final CategoryRepository categoryRepository;

    @Override
    public void run(String... args) {
        seedCategory("Salary", "INCOME");
        seedCategory("Freelance", "INCOME");
        seedCategory("Investments", "INCOME");
        seedCategory("Other Income", "INCOME");

        seedCategory("Food", "EXPENSE");
        seedCategory("Rent", "EXPENSE");
        seedCategory("Utilities", "EXPENSE");
        seedCategory("Entertainment", "EXPENSE");
        seedCategory("Transportation", "EXPENSE");
        seedCategory("Healthcare", "EXPENSE");
        seedCategory("Shopping", "EXPENSE");
        seedCategory("Other Expense", "EXPENSE");
    }

    private void seedCategory(String name, String type) {
        categoryRepository.findByNameAndType(name, type)
                .orElseGet(() -> categoryRepository.save(Category.builder()
                        .name(name)
                        .type(type)
                        .build()));
    }
}
