package com.pxc.restaurant_api.products;

import com.pxc.restaurant_api.categories.CategoryNotFoundException;
import com.pxc.restaurant_api.categories.CategoryRepository;
import com.pxc.restaurant_api.product_images.*;
import com.pxc.restaurant_api.products.dtos.*;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.stream.ImageOutputStream;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

@Service
@AllArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper productMapper;
    private final ProductImageService imageService;

    public List<ProductDtoWithCategory> getProductsEnabled() {
        return productRepository
                .getAllByEnabled(true)
                .stream()
                .map(p -> productMapper.toDtoWithCategory(p))
                .toList();
    }

    public List<ProductDtoWithCategory> getProducts() {
        return productRepository
                .getAll()
                .stream()
                .map(p -> productMapper.toDtoWithCategory(p))
                .toList();
    }

    public ProductDtoWithCategory addProduct(ProductAddRequest request) throws IOException {
        if(request.getImage() == null || request.getImage().isEmpty())
            throw new ImageNotProcessedException("image not found");

        if("image/svg+xml".equals(request.getImage().getContentType()))
            throw new ImageNotProcessedException("svg image not acceptable");

        var category = categoryRepository
                .findById(request.getCategoryId())
                .orElseThrow(CategoryNotFoundException::new);

        var product = productMapper.toEntity(request);
        product.setCategory(category);
        product.setEnabled(false);

        String fileName = imageService.saveFile(request.getImage());
        product.setImageName(fileName);

        if(request.getQuantity() > 0)
            product.setStatus(AvailableStatus.AVAILABLE);
        else product.setStatus(AvailableStatus.OUT_OF_STOCK);

        productRepository.save(product);

        return productMapper.toDtoWithCategory(product);
    }

    public void updateProductTitle(Integer id, ProductUpdateTitleRequest request) {
        var product = productRepository
                .findById(id)
                .orElseThrow(ProductNotFoundException::new);
        product.setTitle(request.getTitle());
        productRepository.save(product);
    }

    public void updateProductDescription(Integer id, ProductUpdateDescRequest request) {
        var product = productRepository
                .findById(id)
                .orElseThrow(ProductNotFoundException::new);
        product.setDescription(request.getDescription());
        productRepository.save(product);
    }

    public void updateProductQuantity(Integer id, ProductUpdateQtyRequest request) {
        var product = productRepository
                .findById(id)
                .orElseThrow(ProductNotFoundException::new);
        product.setQuantity(product.getQuantity() + request.getQuantity());

        if(product.getQuantity() > 0)
            product.setStatus(AvailableStatus.AVAILABLE);

        productRepository.save(product);
    }

    public void updateProductPrice(Integer id, ProductUpdatePriceRequest request) {
        var product = productRepository
                .findById(id)
                .orElseThrow(ProductNotFoundException::new);
        product.setPrice(request.getPrice());
        productRepository.save(product);
    }

    public void updateProductImage(Integer id, ProductUpdateImgRequest request) throws IOException {
        if(request.getImage() == null || request.getImage().isEmpty())
            throw new ImageNotProcessedException("image not found");

        if("image/svg+xml".equals(request.getImage().getContentType()))
            throw new ImageNotProcessedException("svg image not acceptable");

        var product = productRepository
                .findById(id)
                .orElseThrow(ProductNotFoundException::new);

        String newFileName = imageService.saveFile(request.getImage());

        imageService.deleteFile(product.getImageName());

        product.setImageName(newFileName);

        productRepository.save(product);
    }

    public void updateProductEnabled(Integer id, ProductUpdateEnabledRequest request) {
        var product = productRepository
                .findById(id)
                .orElseThrow(ProductNotFoundException::new);
        product.setEnabled(request.getEnabled());
        productRepository.save(product);
    }

    public void updateProductCategory(Integer id, ProductUpdateCategoryRequest request) {
        var category = categoryRepository
                .findById(request.getCategoryId())
                .orElseThrow(CategoryNotFoundException::new);

        var product = productRepository
                .findById(id)
                .orElseThrow(ProductNotFoundException::new);
        product.setCategory(category);

        productRepository.save(product);
    }
}
