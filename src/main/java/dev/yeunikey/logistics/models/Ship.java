package dev.yeunikey.logistics.models;

import dev.yeunikey.logistics.models.interfaces.Transport;

public class Ship implements Transport {

    @Override
    public void deliver() {
        System.out.println("Delivering by sea in a ship.");
    }

}