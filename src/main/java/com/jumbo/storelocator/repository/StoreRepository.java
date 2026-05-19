package com.jumbo.storelocator.repository;

import com.jumbo.storelocator.config.StoreProperties;
import com.jumbo.storelocator.model.Store;
import com.jumbo.storelocator.model.StoreData;
import jakarta.annotation.PostConstruct;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Repository;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Optional;

@Repository
public class StoreRepository {
    private List<Store> stores;
    private final StoreProperties properties;

    public StoreRepository(StoreProperties properties) {
        this.properties = properties;
    }
    @PostConstruct
    public void init() throws IOException{
        ObjectMapper mapper = new ObjectMapper();
        InputStream is = new ClassPathResource(properties.dataFile()).getInputStream();
        StoreData data = mapper.readValue(is, StoreData.class);
        this.stores = List.copyOf(data.stores());
    }

    public List<Store> findAll() {
        return stores;
    }

    public Optional<Store> findByUuid(String uuid) {
        return stores.stream()
                .filter(store -> store.uuid().equals(uuid))
                .findFirst();
    }
}
