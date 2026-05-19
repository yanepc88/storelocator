package com.jumbo.storelocator.controller;

import com.jumbo.storelocator.dto.StoreResponse;
import com.jumbo.storelocator.service.StoreService;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/stores")
@Validated
public class StoreController {
    private final StoreService storeService;

    public StoreController(StoreService storeService) {
        this.storeService = storeService;
    }

    @GetMapping("/nearest")
    public List<StoreResponse> findNearest(
            @RequestParam @Min(-90) @Max(90) double lat,
            @RequestParam @Min(-180) @Max(180) double lng,
            @RequestParam( defaultValue = "5") @Min(1) @Max(50) int limit
    ) {
        return storeService.findNearest(lat, lng, limit);
    }

    @GetMapping("/{uuid}")
    public StoreResponse findByUuid(@PathVariable String uuid) {
        return storeService.findByUuid(uuid);
    }
}
