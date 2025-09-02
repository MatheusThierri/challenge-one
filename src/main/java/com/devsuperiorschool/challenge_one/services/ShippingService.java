package com.devsuperiorschool.challenge_one.services;

import com.devsuperiorschool.challenge_one.entities.Order;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {
    public double getShippingCost(Order order) {
        if (order.getValueBasic() < 100) {
            return 20.0;
        } else if (order.getValueBasic() < 200) {
            return 12.0;
        } else {
            return 0;
        }
    }
}
