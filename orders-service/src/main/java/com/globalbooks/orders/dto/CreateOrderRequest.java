package com.globalbooks.orders.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.List;

public class CreateOrderRequest {

  @NotBlank(message = "Customer ID is required")
  private String customerId;

  @NotBlank(message = "Shipping address is required")
  private String shippingAddress;

  @NotBlank(message = "Payment method is required")
  private String paymentMethod;

  @NotEmpty(message = "Order must contain at least one item")
  @Valid
  private List<OrderItemRequest> items;

  // Constructors
  public CreateOrderRequest() {
  }

  public CreateOrderRequest(String customerId, String shippingAddress, String paymentMethod,
      List<OrderItemRequest> items) {
    this.customerId = customerId;
    this.shippingAddress = shippingAddress;
    this.paymentMethod = paymentMethod;
    this.items = items;
  }

  // Getters and Setters
  public String getCustomerId() {
    return customerId;
  }

  public void setCustomerId(String customerId) {
    this.customerId = customerId;
  }

  public String getShippingAddress() {
    return shippingAddress;
  }

  public void setShippingAddress(String shippingAddress) {
    this.shippingAddress = shippingAddress;
  }

  public String getPaymentMethod() {
    return paymentMethod;
  }

  public void setPaymentMethod(String paymentMethod) {
    this.paymentMethod = paymentMethod;
  }

  public List<OrderItemRequest> getItems() {
    return items;
  }

  public void setItems(List<OrderItemRequest> items) {
    this.items = items;
  }

  // Inner class for order items
  public static class OrderItemRequest {

    @NotBlank(message = "ISBN is required")
    private String isbn;

    @NotNull(message = "Quantity is required")
    @Min(value = 1, message = "Quantity must be at least 1")
    private Integer quantity;

    // Constructors
    public OrderItemRequest() {
    }

    public OrderItemRequest(String isbn, Integer quantity) {
      this.isbn = isbn;
      this.quantity = quantity;
    }

    // Getters and Setters
    public String getIsbn() {
      return isbn;
    }

    public void setIsbn(String isbn) {
      this.isbn = isbn;
    }

    public Integer getQuantity() {
      return quantity;
    }

    public void setQuantity(Integer quantity) {
      this.quantity = quantity;
    }
  }
}