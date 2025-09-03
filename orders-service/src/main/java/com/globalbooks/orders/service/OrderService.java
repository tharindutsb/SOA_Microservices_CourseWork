package main.java.com.globalbooks.orders.service;

import com.globalbooks.orders.dto.CreateOrderRequest;
import com.globalbooks.orders.dto.OrderResponse;
import com.globalbooks.orders.model.Order;
import com.globalbooks.orders.model.OrderItem;
import com.globalbooks.orders.model.OrderStatus;
import com.globalbooks.orders.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class OrderService {

  @Autowired
  private OrderRepository orderRepository;

  @Autowired
  private RestTemplate restTemplate;

  private static final String CATALOG_SERVICE_URL = "http://localhost:8080/catalogservice";

  public OrderResponse createOrder(CreateOrderRequest request) {
    // Create order
    Order order = new Order();
    order.setCustomerId(request.getCustomerId());
    order.setShippingAddress(request.getShippingAddress());
    order.setPaymentMethod(request.getPaymentMethod());
    order.setStatus(OrderStatus.PENDING);

    // Process order items and calculate total
    List<OrderItem> orderItems = request.getItems().stream()
        .map(itemRequest -> {
          // Call CatalogService to get book details and price
          try {
            // Create SOAP request to CatalogService
            String soapRequest = createSoapRequest(itemRequest.getIsbn());
            String response = restTemplate.postForObject(CATALOG_SERVICE_URL, soapRequest, String.class);

            // Parse response to extract book details (simplified)
            String title = extractTitleFromResponse(response);
            BigDecimal price = extractPriceFromResponse(response);

            OrderItem item = new OrderItem(
                itemRequest.getIsbn(),
                title,
                itemRequest.getQuantity(),
                price);
            item.setOrder(order);
            return item;
          } catch (Exception e) {
            // Fallback to placeholder values if service call fails
            OrderItem item = new OrderItem(
                itemRequest.getIsbn(),
                "Book Title (Fallback)",
                itemRequest.getQuantity(),
                new BigDecimal("25.00"));
            item.setOrder(order);
            return item;
          }
        })
        .collect(Collectors.toList());

    order.setOrderItems(orderItems);

    // Calculate total amount
    BigDecimal totalAmount = orderItems.stream()
        .map(OrderItem::getTotalPrice)
        .reduce(BigDecimal.ZERO, BigDecimal::add);
    order.setTotalAmount(totalAmount);

    // Save order
    Order savedOrder = orderRepository.save(order);

    // Convert to response DTO
    return convertToResponse(savedOrder);
  }

  public OrderResponse getOrderById(Long id) {
    Order order = orderRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
    return convertToResponse(order);
  }

  public List<OrderResponse> getOrdersByCustomerId(String customerId) {
    List<Order> orders = orderRepository.findByCustomerId(customerId);
    return orders.stream()
        .map(this::convertToResponse)
        .collect(Collectors.toList());
  }

  public OrderResponse updateOrderStatus(Long id, OrderStatus status) {
    Order order = orderRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
    order.setStatus(status);
    Order updatedOrder = orderRepository.save(order);
    return convertToResponse(updatedOrder);
  }

  private OrderResponse convertToResponse(Order order) {
    OrderResponse response = new OrderResponse();
    response.setId(order.getId());
    response.setCustomerId(order.getCustomerId());
    response.setOrderDate(order.getOrderDate());
    response.setStatus(order.getStatus());
    response.setTotalAmount(order.getTotalAmount());
    response.setShippingAddress(order.getShippingAddress());
    response.setPaymentMethod(order.getPaymentMethod());

    // Convert order items
    List<OrderResponse.OrderItemResponse> itemResponses = order.getOrderItems().stream()
        .map(this::convertToItemResponse)
        .collect(Collectors.toList());
    response.setItems(itemResponses);

    return response;
  }

  private OrderResponse.OrderItemResponse convertToItemResponse(OrderItem item) {
    OrderResponse.OrderItemResponse response = new OrderResponse.OrderItemResponse();
    response.setId(item.getId());
    response.setIsbn(item.getIsbn());
    response.setTitle(item.getTitle());
    response.setQuantity(item.getQuantity());
    response.setUnitPrice(item.getUnitPrice());
    response.setTotalPrice(item.getTotalPrice());
    return response;
  }

  private String createSoapRequest(String isbn) {
    return String.format(
        "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:cat=\"http://globalbooks.com/catalog\">"
            +
            "<soapenv:Header/><soapenv:Body><cat:getBookRequest><cat:isbn>%s</cat:isbn></cat:getBookRequest></soapenv:Body></soapenv:Envelope>",
        isbn);
  }

  private String extractTitleFromResponse(String response) {
    // Simple XML parsing - in production use proper XML parser
    if (response.contains("<title>")) {
      int start = response.indexOf("<title>") + 7;
      int end = response.indexOf("</title>");
      return response.substring(start, end);
    }
    return "Unknown Title";
  }

  private BigDecimal extractPriceFromResponse(String response) {
    // Simple XML parsing - in production use proper XML parser
    if (response.contains("<price>")) {
      int start = response.indexOf("<price>") + 7;
      int end = response.indexOf("</price>");
      String priceStr = response.substring(start, end);
      try {
        return new BigDecimal(priceStr);
      } catch (NumberFormatException e) {
        return new BigDecimal("25.00");
      }
    }
    return new BigDecimal("25.00");
  }
}