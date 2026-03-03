package com.Backend.AirBnb.Strategy;

import com.Backend.AirBnb.Entities.InventoryEntity;

import java.math.BigDecimal;
public interface PricingStrategy {

    BigDecimal calculatePrice(InventoryEntity inventory);
}
