package dev.yeunikey.logistics.models;

import dev.yeunikey.logistics.models.interfaces.Transport;

public class Truck implements Transport {

    @Override
    public void deliver() {
        System.out.println("Delivering by land in a truck.");
    }

}