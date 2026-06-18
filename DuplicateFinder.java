//pemajurmey

import java.util.ArrayList;

abstract class StorageUnit {
    protected String id;
    protected double capacity;

    public StorageUnit(String id, double capacity) {
        this.id = id;
        this.capacity = capacity;
    }

    public abstract void displayInfo();
}

interface Refrigerated {
    void adjustTemp(int temperature);
}

class ColdBox extends StorageUnit implements Refrigerated {
    private int currentTemp;

    public ColdBox(String id, double capacity) {
        super(id, capacity);
        this.currentTemp = 4; // default fridge temp in Celsius
    }

    @Override
    public void adjustTemp(int t) {
        this.currentTemp = t;
        System.out.println("ColdBox [" + id + "] temperature adjusted to " + t + " Celsius");
    }

    @Override
    public void displayInfo() {
        System.out.println("ColdBox ID: " + id + " | Capacity: " + capacity +
                " units | Current Temp: " + currentTemp + " Celsius");
    }
}

public class SmartWarehouse {
    public static void main(String[] args) {
        ArrayList<StorageUnit> warehouse = new ArrayList<>();

        ColdBox box1 = new ColdBox("CB-101", 500.0);
        ColdBox box2 = new ColdBox("CB-102", 750.0);

        warehouse.add(box1);
        warehouse.add(box2);

        box1.adjustTemp(2);
        box2.adjustTemp(-5);

        System.out.println("\n--- Warehouse Inventory ---");
        for (StorageUnit unit : warehouse) {
            unit.displayInfo();
        }
    }
}
