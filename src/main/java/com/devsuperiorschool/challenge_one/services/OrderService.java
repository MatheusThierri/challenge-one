package com.devsuperiorschool.challenge_one.services;

import com.devsuperiorschool.challenge_one.entities.Order;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private final ShippingService shippingService;

    public OrderService(ShippingService shippingService) {
        this.shippingService = shippingService;
    }

    public double calculateOrderTotal(Order order) {
        return order.getValueBasic() - (order.getValueBasic() / 100 * order.getDiscount()) + shippingService.getShippingCost(order);
    }
}
