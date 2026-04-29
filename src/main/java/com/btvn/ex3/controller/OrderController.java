package com.btvn.ex3.controller;

import com.btvn.ex3.model.Order;
import com.btvn.ex3.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping("/orders")
    public String history(
            Long userId,
            Integer page,
            Integer size,
            String status,
            String sortBy,
            String direction,
            Model model) {

        if (page == null) page = 0;
        if (size == null) size = 10;
        if (status == null) status = "ALL";
        if (sortBy == null) sortBy = "createdDate";
        if (direction == null) direction = "desc";

        Page<Order> orderPage = orderService.getOrderHistory(
                userId, page, size, status, sortBy, direction
        );

        model.addAttribute("orders", orderPage.getContent());
        model.addAttribute("currentPage", orderPage.getNumber());
        model.addAttribute("totalPages", orderPage.getTotalPages());
        model.addAttribute("totalItems", orderPage.getTotalElements());

        model.addAttribute("status", status);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("direction", direction);

        return "orders/history";
    }
}