package main.java.com.globalbooks.orders.controller;

import com.globalbooks.orders.dto.CreateOrderRequest;
import com.globalbooks.orders.dto.OrderResponse;
import com.globalbooks.orders.model.OrderStatus;
import com.globalbooks.orders.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@CrossOrigin(origins = "*")
public class OrderController {

  @Autowired
  private OrderService orderService;

  @PostMapping
  public ResponseEntity<OrderResponse> createOrder(@Valid @RequestBody CreateOrderRequest request) {
    OrderResponse order = orderService.createOrder(request);
    return new ResponseEntity<>(order, HttpStatus.CREATED);
  }

  @GetMapping("/{id}")
  public ResponseEntity<OrderResponse> getOrderById(@PathVariable Long id) {
    OrderResponse order = orderService.getOrderById(id);
    return ResponseEntity.ok(order);
  }

  @GetMapping("/customer/{customerId}")
  public ResponseEntity<List<OrderResponse>> getOrdersByCustomerId(@PathVariable String customerId) {
    List<OrderResponse> orders = orderService.getOrdersByCustomerId(customerId);
    return ResponseEntity.ok(orders);
  }

  @PutMapping("/{id}/status")
  public ResponseEntity<OrderResponse> updateOrderStatus(
      @PathVariable Long id,
      @RequestParam OrderStatus status) {
    OrderResponse order = orderService.updateOrderStatus(id, status);
    return ResponseEntity.ok(order);
  }

  @GetMapping("/health")
  public ResponseEntity<String> health() {
    return ResponseEntity.ok("Orders Service is running!");
  }
}