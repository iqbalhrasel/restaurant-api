package com.pxc.restaurant_api.banners;

import com.pxc.restaurant_api.commons.ErrorDto;
import com.pxc.restaurant_api.product_images.ImageNotProcessedException;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("banners")
public class BannerController {
    private final BannerService bannerService;

    @GetMapping
    public ResponseEntity<List<BannerDto>> getActiveBanners(){
        return ResponseEntity.ok(bannerService.getActiveBanners());
    }

    @GetMapping("/admin")
    public ResponseEntity<List<BannerDto>> getAllBanners(){
        return ResponseEntity.ok(bannerService.getAllBanners());
    }

    @PostMapping(value = "/admin", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<BannerDto> addNewBanner(@Valid @ModelAttribute AddBannerRequest request){
        return ResponseEntity.ok(bannerService.addNewBanner(request));
    }

    @PutMapping("/admin/{id}")
    public ResponseEntity<Void> toggleBannerView(@PathVariable(name = "id") Integer id,
                                                      @Valid @RequestBody BannerViewRequest request){
        bannerService.toggleBannerView(id, request);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/admin/{id}")
    public ResponseEntity<Void> deleteBanner(@PathVariable(name = "id") Integer id){
        bannerService.deleteBanner(id);
        return ResponseEntity.ok().build();
    }

    @ExceptionHandler(ImageNotProcessedException.class)
    private ResponseEntity<ErrorDto> handleImageNotProcess(Exception e){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorDto(e.getMessage()));
    }

    @ExceptionHandler(BannerNotFoundException.class)
    private ResponseEntity<ErrorDto> handleBannerNotFound(){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorDto("Banner not found"));
    }
}
