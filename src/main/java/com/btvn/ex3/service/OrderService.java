package com.btvn.ex3.service;

import com.btvn.ex3.model.Order;
import com.btvn.ex3.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public Page<Order> getOrderHistory(Long userId,
                                       int page,
                                       int size,
                                       String status,
                                       String sortBy,
                                       String direction) {

        // Bẫy 1: page âm
        if (page < 0) {
            page = 0;
        }

        // Bẫy 2: sortBy sai
        List<String> allowSort = List.of("createdDate", "totalAmount");

        if (!allowSort.contains(sortBy)) {
            sortBy = "createdDate";
        }

        Sort sort = direction.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Order> result;

        if (status == null || status.equalsIgnoreCase("ALL")) {
            result = orderRepository.findByUserId(userId, pageable);
        } else {
            result = orderRepository.findByUserIdAndStatus(userId, status, pageable);
        }

        if (page >= result.getTotalPages() && result.getTotalPages() > 0) {
            pageable = PageRequest.of(result.getTotalPages() - 1, size, sort);

            if (status == null || status.equalsIgnoreCase("ALL")) {
                result = orderRepository.findByUserId(userId, pageable);
            } else {
                result = orderRepository.findByUserIdAndStatus(userId, status, pageable);
            }
        }

        return result;
    }
}