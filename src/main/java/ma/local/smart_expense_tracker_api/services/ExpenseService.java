package ma.local.smart_expense_tracker_api.services;

import ma.local.smart_expense_tracker_api.dtos.ExpenseDto;
import ma.local.smart_expense_tracker_api.dtos.ExpenseSummaryDto;
import ma.local.smart_expense_tracker_api.entities.Category;
import ma.local.smart_expense_tracker_api.entities.CategoryType;
import ma.local.smart_expense_tracker_api.entities.Expense;
import ma.local.smart_expense_tracker_api.entities.User;
import ma.local.smart_expense_tracker_api.exceptions.ResourceNotFoundException;
import ma.local.smart_expense_tracker_api.repositories.CategoryRepository;
import ma.local.smart_expense_tracker_api.repositories.ExpenseRepository;
import ma.local.smart_expense_tracker_api.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    public ExpenseService(ExpenseRepository expenseRepository, CategoryRepository categoryRepository, UserRepository userRepository) {
        this.expenseRepository = expenseRepository;
        this.categoryRepository = categoryRepository;
        this.userRepository = userRepository;
    }

    public ExpenseDto createExpense(ExpenseDto expenseDto, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Category category = categoryRepository.findByIdAndUserId(expenseDto.getCategoryId(), userId)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        Expense expense = new Expense();
        expense.setAmount(expenseDto.getAmount());
        expense.setDescription(expenseDto.getDescription());
        expense.setDate(expenseDto.getDate());
        expense.setCategory(category);
        expense.setUser(user);

        expense = expenseRepository.save(expense);
        return mapToDto(expense);
    }

    public List<ExpenseDto> getAllExpenses(Long userId) {
        return expenseRepository.findByUserId(userId).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public ExpenseDto getExpenseById(Long id, Long userId) {
        Expense expense = expenseRepository.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found"));
        return mapToDto(expense);
    }

    public ExpenseDto updateExpense(Long id, ExpenseDto expenseDto, Long userId) {
        Expense expense = expenseRepository.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found"));

        Category category = categoryRepository.findByIdAndUserId(expenseDto.getCategoryId(), userId)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        expense.setAmount(expenseDto.getAmount());
        expense.setDescription(expenseDto.getDescription());
        expense.setDate(expenseDto.getDate());
        expense.setCategory(category);

        expense = expenseRepository.save(expense);
        return mapToDto(expense);
    }

    public void deleteExpense(Long id, Long userId) {
        Expense expense = expenseRepository.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found"));
        expenseRepository.delete(expense);
    }

    public ExpenseSummaryDto getExpenseSummary(Long userId) {
        List<Expense> expenses = expenseRepository.findByUserId(userId);
        
        BigDecimal totalIncome = BigDecimal.ZERO;
        BigDecimal totalExpense = BigDecimal.ZERO;
        Map<String, BigDecimal> expensesByCategory = new HashMap<>();

        for (Expense expense : expenses) {
            BigDecimal amount = expense.getAmount();
            Category category = expense.getCategory();

            if (category.getType() == CategoryType.INCOME) {
                totalIncome = totalIncome.add(amount);
            } else {
                totalExpense = totalExpense.add(amount);
                
                // Track breakdown by category for expenses
                expensesByCategory.merge(category.getName(), amount, BigDecimal::add);
            }
        }

        BigDecimal balance = totalIncome.subtract(totalExpense);

        return new ExpenseSummaryDto(totalIncome, totalExpense, balance, expensesByCategory);
    }

    private ExpenseDto mapToDto(Expense expense) {
        ExpenseDto dto = new ExpenseDto();
        dto.setId(expense.getId());
        dto.setAmount(expense.getAmount());
        dto.setDescription(expense.getDescription());
        dto.setDate(expense.getDate());
        dto.setCategoryId(expense.getCategory().getId());
        dto.setCategoryName(expense.getCategory().getName());
        return dto;
    }
}
