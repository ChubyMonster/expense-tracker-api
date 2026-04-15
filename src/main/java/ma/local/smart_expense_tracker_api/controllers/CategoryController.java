package ma.local.smart_expense_tracker_api.controllers;

import jakarta.validation.Valid;
import ma.local.smart_expense_tracker_api.dtos.CategoryDto;
import ma.local.smart_expense_tracker_api.security.CustomUserDetails;
import ma.local.smart_expense_tracker_api.services.CategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public ResponseEntity<List<CategoryDto>> getAllCategories(@AuthenticationPrincipal CustomUserDetails userDetails) {
        List<CategoryDto> categories = categoryService.getAllCategories(userDetails.getUser().getId());
        return ResponseEntity.ok(categories);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryDto> getCategoryById(
            @PathVariable Long id,
            @AuthenticationPrincipal CustomUserDetails userDetails) {
        CategoryDto category = categoryService.getCategoryById(id, userDetails.getUser().getId());
        return ResponseEntity.ok(category);
    }

    @PostMapping
    public ResponseEntity<CategoryDto> createCategory(
            @Valid @RequestBody CategoryDto categoryDto,
            @AuthenticationPrincipal CustomUserDetails userDetails) {
        CategoryDto createdCategory = categoryService.createCategory(categoryDto, userDetails.getUser().getId());
        return new ResponseEntity<>(createdCategory, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoryDto> updateCategory(
            @PathVariable Long id,
            @Valid @RequestBody CategoryDto categoryDto,
            @AuthenticationPrincipal CustomUserDetails userDetails) {
        CategoryDto updatedCategory = categoryService.updateCategory(id, categoryDto, userDetails.getUser().getId());
        return ResponseEntity.ok(updatedCategory);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(
            @PathVariable Long id,
            @AuthenticationPrincipal CustomUserDetails userDetails) {
        categoryService.deleteCategory(id, userDetails.getUser().getId());
        return ResponseEntity.noContent().build();
    }
}
