package com.jumbo.storelocator.service;

import com.jumbo.storelocator.dto.StoreResponse;
import com.jumbo.storelocator.exception.StoreNotFoundException;
import com.jumbo.storelocator.model.Store;
import com.jumbo.storelocator.repository.StoreRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
@Service
public class StoreService {
    private static final double EARTH_RADIUS_KM = 6371.0;
    private final StoreRepository storeRepository;

    public StoreService(StoreRepository storeRepository) {
        this.storeRepository = storeRepository;
    }

    public List<StoreResponse> findNearest(double lat, double lng, int limit) {
        return storeRepository.findAll().stream()
                .map(store -> toResponse(store, calculateDistanceKm(lat, lng, store.latitude(), store.longitude())))
                .sorted(Comparator.comparingDouble(StoreResponse::distanceKm))
                .limit(limit)
                .toList();
    }

    public StoreResponse findByUuid(String uuid) {
        Store store = storeRepository.findByUuid(uuid)
                .orElseThrow(() -> new StoreNotFoundException(uuid));
        return toResponse(store, 0);
    }

    private double calculateDistanceKm(double lat1, double lng1, double lat2, double lng2) {
        double dLat = Math.toRadians(lat2 - lat1);
        double dLng = Math.toRadians(lng2 - lng1);

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLng / 2) * Math.sin(dLng / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        return EARTH_RADIUS_KM * c;
    }

    private StoreResponse toResponse(Store store, double distanceKm) {
        return new StoreResponse(
                store.uuid(),
                store.addressName(),
                store.city(),
                store.postalCode(),
                store.street(),
                store.street2(),
                store.latitude(),
                store.longitude(),
                store.todayOpen(),
                store.todayClose(),
                store.locationType(),
                store.collectionPoint(),
                Math.round(distanceKm * 100.0) / 100.0
        );
    }
}
