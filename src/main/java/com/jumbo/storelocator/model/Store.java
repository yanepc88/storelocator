package com.jumbo.storelocator.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Store (
        String uuid,
        String addressName,
        String city,
        String postalCode,
        String street,
        String street2,
        String street3,
        double latitude,
        double longitude,
        String complexNumber,
        String todayOpen,
        String todayClose,
        String locationType,
        String sapStoreID,
        Boolean collectionPoint
) {
}

