package main.java.com.globalbooks.orders.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
@Table(name = "order_items")
public class OrderItem {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "order_id", nullable = false)
  private Order order;

  @NotBlank(message = "ISBN is required")
  @Column(name = "isbn", nullable = false)
  private String isbn;

  @NotBlank(message = "Book title is required")
  @Column(name = "title", nullable = false)
  private String title;

  @NotNull(message = "Quantity is required")
  @Min(value = 1, message = "Quantity must be at least 1")
  @Column(name = "quantity", nullable = false)
  private Integer quantity;

  @NotNull(message = "Unit price is required")
  @DecimalMin(value = "0.01", message = "Unit price must be greater than 0")
  @Column(name = "unit_price", nullable = false, precision = 10, scale = 2)
  private BigDecimal unitPrice;

  @NotNull(message = "Total price is required")
  @DecimalMin(value = "0.01", message = "Total price must be greater than 0")
  @Column(name = "total_price", nullable = false, precision = 10, scale = 2)
  private BigDecimal totalPrice;

  // Constructors
  public OrderItem() {
  }

  public OrderItem(String isbn, String title, Integer quantity, BigDecimal unitPrice) {
    this.isbn = isbn;
    this.title = title;
    this.quantity = quantity;
    this.unitPrice = unitPrice;
    this.totalPrice = unitPrice.multiply(BigDecimal.valueOf(quantity));
  }

  // Getters and Setters
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public Order getOrder() {
    return order;
  }

  public void setOrder(Order order) {
    this.order = order;
  }

  public String getIsbn() {
    return isbn;
  }

  public void setIsbn(String isbn) {
    this.isbn = isbn;
  }

  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public Integer getQuantity() {
    return quantity;
  }

  public void setQuantity(Integer quantity) {
    this.quantity = quantity;
    if (this.unitPrice != null) {
      this.totalPrice = this.unitPrice.multiply(BigDecimal.valueOf(quantity));
    }
  }

  public BigDecimal getUnitPrice() {
    return unitPrice;
  }

  public void setUnitPrice(BigDecimal unitPrice) {
    this.unitPrice = unitPrice;
    if (this.quantity != null) {
      this.totalPrice = unitPrice.multiply(BigDecimal.valueOf(quantity));
    }
  }

  public BigDecimal getTotalPrice() {
    return totalPrice;
  }

  public void setTotalPrice(BigDecimal totalPrice) {
    this.totalPrice = totalPrice;
  }
}