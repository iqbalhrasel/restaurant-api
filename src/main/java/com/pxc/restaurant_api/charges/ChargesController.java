package com.pxc.restaurant_api.charges;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@AllArgsConstructor
@RestController
@RequestMapping("/charges")
public class ChargesController {
    private final ChargesService chargesService;

    @GetMapping
    public ResponseEntity<ChargesDto> getDiscountData(){
        return ResponseEntity.ok(chargesService.getChargesData());
    }

    @PostMapping("/admin/discount")
    public ResponseEntity<?> updateDiscountData(@RequestBody @Valid DiscountUpdateRequest request){
        chargesService.updateDiscountData(request);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/admin/delivery")
    public ResponseEntity<?> updateDeliveryCharge(@RequestBody @Valid DeliveryChargeUpdateRequest request){
        chargesService.updateDeliveryCharge(request);
        return ResponseEntity.ok().build();
    }
}
