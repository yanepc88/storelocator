package com.jumbo.storelocator.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;
@JsonIgnoreProperties(ignoreUnknown = true)
public record StoreData(List<Store> stores) {
}
