package ra.demo.service.impl;

import org.springframework.stereotype.Service;
import ra.demo.service.OrderService;

@Service
public class OrderServiceImpl implements OrderService {

    @Override
    public String getHealthStatus() {
        return "Order Service is Up";
    }
}
