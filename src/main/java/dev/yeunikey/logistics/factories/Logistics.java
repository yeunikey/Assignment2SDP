package dev.yeunikey.logistics.factories;

import dev.yeunikey.logistics.models.interfaces.Transport;

public abstract class Logistics {

    protected abstract Transport createTransport();

    public void planDelivery() {
        Transport transport = createTransport();
        transport.deliver();
    }

}