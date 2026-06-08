package com.pxc.restaurant_api.banners;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BannerRepository extends JpaRepository<Banner, Integer> {
    List<Banner> findAllByEnabled(boolean enabled);
}
