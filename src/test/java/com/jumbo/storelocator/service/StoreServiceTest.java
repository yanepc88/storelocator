package com.jumbo.storelocator.service;

import com.jumbo.storelocator.dto.StoreResponse;
import com.jumbo.storelocator.model.Store;
import com.jumbo.storelocator.repository.StoreRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StoreServiceTest {
    @Mock
    private StoreRepository storeRepository;

    @InjectMocks
    private StoreService storeService;

    private List<Store> testStores;

    @BeforeEach
    void setUp() {
        testStores = List.of(
                new Store("uuid-1", "Jumbo Delft", "Delft", "2611 DC",
                        "Bastiaansplein", "135", null, 52.009115, 4.36472,
                        "31000", "08:00", "22:00", "Supermarkt", "1001", null),
                new Store("uuid-2", "Jumbo Den Haag", "Den Haag", "2496 SE",
                        "Oude Kustlijn", "6", null, 52.041106, 4.369199,
                        "31001", "08:00", "21:00", "Supermarkt", "1002", true),
                new Store("uuid-3", "Jumbo Rotterdam", "Rotterdam", "3011 AA",
                        "Coolsingel", "1", null, 51.9225, 4.47917,
                        "31002", "08:00", "20:00", "Supermarkt", "1003", null)
        );
    }

    @Test
    void findNearest_returnsStoresSortedByDistance() {
        when(storeRepository.findAll()).thenReturn(testStores);

        // Search from Delft center
        List<StoreResponse> result = storeService.findNearest(52.0116, 4.3571, 3);

        assertEquals(3, result.size());
        assertEquals("Jumbo Delft", result.get(0).addressName());
        assertEquals("Jumbo Den Haag", result.get(1).addressName());
        assertEquals("Jumbo Rotterdam", result.get(2).addressName());
    }

    @Test
    void findNearest_respectsLimit() {
        when(storeRepository.findAll()).thenReturn(testStores);

        List<StoreResponse> result = storeService.findNearest(52.0116, 4.3571, 1);

        assertEquals(1, result.size());
        assertEquals("Jumbo Delft", result.getFirst().addressName());
    }

    @Test
    void findNearest_distanceIsPositive() {
        when(storeRepository.findAll()).thenReturn(testStores);

        List<StoreResponse> result = storeService.findNearest(52.0116, 4.3571, 3);

        result.forEach(store -> assertTrue(store.distanceKm() >= 0));
    }

    @Test
    void findNearest_distancesAreInAscendingOrder() {
        when(storeRepository.findAll()).thenReturn(testStores);

        List<StoreResponse> result = storeService.findNearest(52.0116, 4.3571, 3);

        for (int i = 1; i < result.size(); i++) {
            assertTrue(result.get(i).distanceKm() >= result.get(i - 1).distanceKm());
        }
    }

    @Test
    void findNearest_sameLocationReturnsZeroDistance() {
        when(storeRepository.findAll()).thenReturn(testStores);

        // Search from exact store location
        List<StoreResponse> result = storeService.findNearest(52.009115, 4.36472, 1);

        assertEquals(0.0, result.getFirst().distanceKm());
    }

}