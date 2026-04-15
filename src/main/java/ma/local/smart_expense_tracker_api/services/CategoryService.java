package ma.local.smart_expense_tracker_api.services;

import ma.local.smart_expense_tracker_api.dtos.CategoryDto;
import ma.local.smart_expense_tracker_api.entities.Category;
import ma.local.smart_expense_tracker_api.entities.User;
import ma.local.smart_expense_tracker_api.exceptions.ResourceNotFoundException;
import ma.local.smart_expense_tracker_api.repositories.CategoryRepository;
import ma.local.smart_expense_tracker_api.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    public CategoryService(CategoryRepository categoryRepository, UserRepository userRepository) {
        this.categoryRepository = categoryRepository;
        this.userRepository = userRepository;
    }

    public CategoryDto createCategory(CategoryDto categoryDto, Long userId) {
        if (categoryRepository.existsByNameAndUserId(categoryDto.getName(), userId)) {
            throw new IllegalArgumentException("Category with this name already exists");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Category category = new Category();
        category.setName(categoryDto.getName());
        category.setType(categoryDto.getType());
        category.setUser(user);

        category = categoryRepository.save(category);
        return mapToDto(category);
    }

    public List<CategoryDto> getAllCategories(Long userId) {
        return categoryRepository.findByUserId(userId).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public CategoryDto getCategoryById(Long id, Long userId) {
        Category category = categoryRepository.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        return mapToDto(category);
    }

    public CategoryDto updateCategory(Long id, CategoryDto categoryDto, Long userId) {
        Category category = categoryRepository.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        category.setName(categoryDto.getName());
        category.setType(categoryDto.getType());

        category = categoryRepository.save(category);
        return mapToDto(category);
    }

    public void deleteCategory(Long id, Long userId) {
        Category category = categoryRepository.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        categoryRepository.delete(category);
    }

    private CategoryDto mapToDto(Category category) {
        CategoryDto dto = new CategoryDto();
        dto.setId(category.getId());
        dto.setName(category.getName());
        dto.setType(category.getType());
        return dto;
    }
}
