package com.globalbooks.orders.repository;

import com.globalbooks.orders.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

  List<Order> findByCustomerId(String customerId);

  List<Order> findByStatus(com.globalbooks.orders.model.OrderStatus status);

  List<Order> findByCustomerIdAndStatus(String customerId, com.globalbooks.orders.model.OrderStatus status);
}