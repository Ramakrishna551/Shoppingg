package com.ecom.service;

import com.ecom.entity.PurchaseOrder;
import com.ecom.entity.User;
import com.ecom.repository.PurchaseOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private PurchaseOrderRepository purchaseOrderRepository;

    public PurchaseOrder saveOrder(PurchaseOrder order) {
        return purchaseOrderRepository.save(order);
    }

    public List<PurchaseOrder> getOrdersByUser(User user) {
        return purchaseOrderRepository.findByUserOrderByOrderDateDesc(user);
    }
}
