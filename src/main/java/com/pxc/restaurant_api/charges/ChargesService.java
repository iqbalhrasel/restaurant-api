package com.pxc.restaurant_api.charges;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class ChargesService {
    private final ChargesRepository chargesRepository;

    public ChargesDto getChargesData() {
        var charges = chargesRepository.findAll().getFirst();
        return new ChargesDto(charges.getDiscount(), charges.getDelivery());
    }

    public void updateDiscountData(DiscountUpdateRequest request) {
        var charges = chargesRepository.findAll().getFirst();
        charges.setDiscount(request.getDiscountAmount());

        chargesRepository.save(charges);
    }

    public void updateDeliveryCharge(DeliveryChargeUpdateRequest request) {
        var charges = chargesRepository.findAll().getFirst();
        charges.setDelivery(request.getDeliveryCharge());

        chargesRepository.save(charges);
    }
}
