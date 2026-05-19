package com.jumbo.storelocator.exception;

public class StoreNotFoundException extends RuntimeException {
    public StoreNotFoundException(String uuid) {
        super("Store not found with uuid: " + uuid);
     }
}
