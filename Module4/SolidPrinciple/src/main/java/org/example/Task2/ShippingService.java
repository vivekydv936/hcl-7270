package org.example.Task2;

public class ShippingService {
    public double calculateShipping(ShippingStrategy strategy) {
        return strategy.calculateCost();
    }


}
