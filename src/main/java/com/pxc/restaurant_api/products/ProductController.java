package com.pxc.restaurant_api.products;

import com.pxc.restaurant_api.commons.ErrorDto;
import com.pxc.restaurant_api.product_images.ImageNotFoundException;
import com.pxc.restaurant_api.product_images.ImageNotProcessedException;
import com.pxc.restaurant_api.products.dtos.*;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService productService;

    @GetMapping
    public ResponseEntity<List<ProductDtoWithCategory>> getProductsEnabled(){
        return ResponseEntity.ok(productService.getProductsEnabled());
    }

    @GetMapping("/admin")
    public ResponseEntity<List<ProductDtoWithCategory>> getProducts(){
        return ResponseEntity.ok(productService.getProducts());
    }

    @PostMapping(value = "/admin", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> addProduct(@Valid @ModelAttribute ProductAddRequest request){
        try {
            var dto = productService.addProduct(request);
            return ResponseEntity.ok(dto);
        } catch (IOException e) {
            throw new ImageNotProcessedException(e.getMessage());
        }
    }

    @PutMapping("/admin/{id}/title")
    public ResponseEntity<?> updateProductTitle(@PathVariable(name = "id") Integer id,
                                                @Valid @RequestBody ProductUpdateTitleRequest request){
        productService.updateProductTitle(id, request);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/admin/{id}/category")
    public ResponseEntity<?> updateProductCategory(@PathVariable(name = "id") Integer id,
                                                @Valid @RequestBody ProductUpdateCategoryRequest request){
        productService.updateProductCategory(id, request);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/admin/{id}/description")
    public ResponseEntity<?> updateProductDescription(@PathVariable(name = "id") Integer id,
                                                @Valid @RequestBody ProductUpdateDescRequest request){
        productService.updateProductDescription(id, request);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/admin/{id}/quantity")
    public ResponseEntity<?> updateProductQuantity(@PathVariable(name = "id") Integer id,
                                                @Valid @RequestBody ProductUpdateQtyRequest request){
        productService.updateProductQuantity(id, request);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/admin/{id}/price")
    public ResponseEntity<?> updateProductPrice(@PathVariable(name = "id") Integer id,
                                                @Valid @RequestBody ProductUpdatePriceRequest request){
        productService.updateProductPrice(id, request);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/admin/{id}/enabled")
    public ResponseEntity<?> updateProductEnabled(@PathVariable(name = "id") Integer id,
                                                @Valid @RequestBody ProductUpdateEnabledRequest request){
        productService.updateProductEnabled(id, request);
        return ResponseEntity.ok().build();
    }

    @PutMapping(value = "/admin/{id}/image", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> updateProductImage(@PathVariable(name = "id") Integer id,
                                                @Valid @ModelAttribute ProductUpdateImgRequest request){
        try {
            productService.updateProductImage(id, request);
            return ResponseEntity.ok().build();
        } catch (IOException e) {
            throw new ImageNotProcessedException(e.getMessage());
        }
    }

    @ExceptionHandler(ImageNotProcessedException.class)
    private ResponseEntity<ErrorDto> handleImageNotProcess(Exception e){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorDto(e.getMessage()));
    }

    @ExceptionHandler(ImageNotFoundException.class)
    private ResponseEntity<ErrorDto> handleImageNotFound(Exception e){
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ErrorDto("Product image not found"));
    }

    @ExceptionHandler(ProductNotFoundException.class)
    private ResponseEntity<ErrorDto> handleProductNotFound(){
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ErrorDto("Product not found"));
    }
}
