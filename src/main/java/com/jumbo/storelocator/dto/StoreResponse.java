package com.jumbo.storelocator.dto;

public record StoreResponse(
        String uuid,
        String addressName,
        String city,
        String postalCode,
        String street,
        String street2,
        double latitude,
        double longitude,
        String todayOpen,
        String todayClose,
        String locationType,
        Boolean collectionPoint,
        double distanceKm
) {
}
