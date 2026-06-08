package com.pxc.restaurant_api.banners;

import com.pxc.restaurant_api.product_images.ImageNotProcessedException;
import com.pxc.restaurant_api.product_images.ProductImageService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@AllArgsConstructor
@Service
public class BannerService {
    private final BannerRepository bannerRepository;
    private final ProductImageService imageService;

    public List<BannerDto> getActiveBanners() {
        return bannerRepository
                .findAllByEnabled(true)
                .stream()
                .map(b ->
                        new BannerDto(
                                b.getId(),
                                b.getTitle(),
                                b.getImageName(),
                                b.isEnabled()
                        )
                )
                .toList();
    }

    public List<BannerDto> getAllBanners() {
        return bannerRepository
                .findAll()
                .stream()
                .map(b ->
                        new BannerDto(
                                b.getId(),
                                b.getTitle(),
                                b.getImageName(),
                                b.isEnabled()
                        )
                )
                .toList();
    }

    public BannerDto addNewBanner(AddBannerRequest request) {
        if(request.getImage() == null || request.getImage().isEmpty())
            throw new ImageNotProcessedException("image not found");

        if("image/svg+xml".equals(request.getImage().getContentType()))
            throw new ImageNotProcessedException("svg image not acceptable");

        var banner = new Banner();
        banner.setTitle(request.getTitle());
        banner.setEnabled(request.getEnabled());

        try {
            String fileName = imageService.saveFile(request.getImage());
            banner.setImageName(fileName);
        } catch (IOException e) {
            throw new ImageNotProcessedException("Couldn't save image");
        }

        bannerRepository.save(banner);

        return new BannerDto(
                banner.getId(),
                banner.getTitle(),
                banner.getImageName(),
                banner.isEnabled()
        );
    }

    public void toggleBannerView(Integer id, BannerViewRequest request) {
        var banner = bannerRepository
                .findById(id)
                .orElseThrow(BannerNotFoundException::new);
        banner.setEnabled(request.getEnabled());
        bannerRepository.save(banner);
    }

    public void deleteBanner(Integer id) {
        var banner = bannerRepository
                .findById(id)
                .orElseThrow(BannerNotFoundException::new);

        imageService.deleteFile(banner.getImageName());

        bannerRepository.delete(banner);
    }
}
