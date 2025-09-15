package dev.yeunikey.logistics;

import dev.yeunikey.Application;
import dev.yeunikey.logistics.factories.Logistics;
import dev.yeunikey.logistics.factories.RoadLogistics;
import dev.yeunikey.logistics.factories.SeaLogistics;

public class LogisticsApp implements Application {

    @Override
    public void start() {
        Logistics logistics;

        logistics = new RoadLogistics();
        logistics.planDelivery(); // Delivering by land in a truck.

        logistics = new SeaLogistics();
        logistics.planDelivery(); // Delivering by sea in a ship.
    }

}
