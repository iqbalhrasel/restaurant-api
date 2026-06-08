package com.pxc.restaurant_api.categories;

import com.pxc.restaurant_api.commons.ErrorDto;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("categories")
public class CategoryController {
    private final CategoryService categoryService;

    @GetMapping
    public ResponseEntity<List<CategoryDto>> getAllCategories(){
        return ResponseEntity.ok(categoryService.getAllCategories());
    }

    @PostMapping("/admin")
    public ResponseEntity<CategoryDto> addCategory(@RequestBody @Valid CategoryAddRequest request){
        var dto = categoryService.addCategory(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @PutMapping("/admin/{id}")
    public ResponseEntity<Void> updateCategory(@PathVariable(name = "id") Integer id,
                                               @RequestBody @Valid CategoryUpdateRequest request){
        categoryService.updateCategory(id, request);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @ExceptionHandler(CategoryNotFoundException.class)
    public ResponseEntity<ErrorDto> handleCategoryNotFound(){
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ErrorDto("Category not found"));
    }
}
