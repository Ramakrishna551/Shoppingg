package com.ecom.controller;

import com.ecom.entity.PurchaseOrder;
import com.ecom.entity.OrderItem;
import com.ecom.entity.User;
import com.ecom.model.CartItem;
import com.ecom.service.OrderService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Date;
import java.util.List;

@Controller
public class CheckoutController {

    @Autowired
    private OrderService orderService;

    @GetMapping("/checkout")
    public String checkoutPage(HttpSession session, Model model) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null) {
            return "redirect:/login";
        }

        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        if (cart == null || cart.isEmpty()) {
            return "redirect:/cart";
        }

        double total = cart.stream().mapToDouble(CartItem::getTotalPrice).sum();
        model.addAttribute("total", total);
        model.addAttribute("user", user);

        return "checkout";
    }

    @PostMapping("/checkout")
    public String placeOrder(HttpSession session) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null) {
            return "redirect:/login";
        }

        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        if (cart == null || cart.isEmpty()) {
            return "redirect:/cart";
        }

        double total = cart.stream().mapToDouble(CartItem::getTotalPrice).sum();

        PurchaseOrder order = new PurchaseOrder(user, new Date(), total, "Pending");

        for (CartItem cItem : cart) {
            OrderItem oItem = new OrderItem(cItem.getProduct(), cItem.getQuantity(), cItem.getProduct().getPrice());
            order.addItem(oItem);
        }

        orderService.saveOrder(order);

        // Clear cart after place order
        session.removeAttribute("cart");

        return "redirect:/orders";
    }

    @GetMapping("/orders")
    public String viewOrders(HttpSession session, Model model) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null) {
            return "redirect:/login";
        }

        List<PurchaseOrder> orders = orderService.getOrdersByUser(user);
        model.addAttribute("orders", orders);
        
        return "orders";
    }
}
