package ma.local.smart_expense_tracker_api.controllers;

import jakarta.validation.Valid;
import ma.local.smart_expense_tracker_api.dtos.ExpenseDto;
import ma.local.smart_expense_tracker_api.dtos.ExpenseSummaryDto;
import ma.local.smart_expense_tracker_api.security.CustomUserDetails;
import ma.local.smart_expense_tracker_api.services.ExpenseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @GetMapping
    public ResponseEntity<List<ExpenseDto>> getAllExpenses(@AuthenticationPrincipal CustomUserDetails userDetails) {
        List<ExpenseDto> expenses = expenseService.getAllExpenses(userDetails.getUser().getId());
        return ResponseEntity.ok(expenses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExpenseDto> getExpenseById(
            @PathVariable Long id,
            @AuthenticationPrincipal CustomUserDetails userDetails) {
        ExpenseDto expense = expenseService.getExpenseById(id, userDetails.getUser().getId());
        return ResponseEntity.ok(expense);
    }

    @PostMapping
    public ResponseEntity<ExpenseDto> createExpense(
            @Valid @RequestBody ExpenseDto expenseDto,
            @AuthenticationPrincipal CustomUserDetails userDetails) {
        ExpenseDto createdExpense = expenseService.createExpense(expenseDto, userDetails.getUser().getId());
        return new ResponseEntity<>(createdExpense, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ExpenseDto> updateExpense(
            @PathVariable Long id,
            @Valid @RequestBody ExpenseDto expenseDto,
            @AuthenticationPrincipal CustomUserDetails userDetails) {
        ExpenseDto updatedExpense = expenseService.updateExpense(id, expenseDto, userDetails.getUser().getId());
        return ResponseEntity.ok(updatedExpense);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExpense(
            @PathVariable Long id,
            @AuthenticationPrincipal CustomUserDetails userDetails) {
        expenseService.deleteExpense(id, userDetails.getUser().getId());
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/summary")
    public ResponseEntity<ExpenseSummaryDto> getExpenseSummary(@AuthenticationPrincipal CustomUserDetails userDetails) {
        ExpenseSummaryDto summary = expenseService.getExpenseSummary(userDetails.getUser().getId());
        return ResponseEntity.ok(summary);
    }
}
