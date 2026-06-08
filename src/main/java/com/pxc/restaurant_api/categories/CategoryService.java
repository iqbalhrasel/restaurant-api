package com.pxc.restaurant_api.categories;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryDto addCategory(CategoryAddRequest request) {
        var category = new Category();
        category.setName(request.getName());

        categoryRepository.save(category);

        return new CategoryDto(category.getId(), category.getName());
    }

    public void updateCategory(Integer id, @Valid CategoryUpdateRequest request) {
        var category = categoryRepository
                .findById(id)
                .orElseThrow(CategoryNotFoundException::new);
        category.setName(request.getName());
        categoryRepository.save(category);
    }

    public List<CategoryDto> getAllCategories() {
        return categoryRepository
                .findAll()
                .stream()
                .map(c -> new CategoryDto(c.getId(), c.getName()))
                .toList();
    }
}
