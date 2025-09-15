package dev.yeunikey.logistics.factories;

import dev.yeunikey.logistics.models.Truck;
import dev.yeunikey.logistics.models.interfaces.Transport;

public class RoadLogistics extends dev.yeunikey.logistics.factories.Logistics {

    @Override
    protected Transport createTransport() {
        return new Truck();
    }

}