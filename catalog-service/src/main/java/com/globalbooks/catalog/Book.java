package com.globalbooks.catalog;

import java.io.Serializable;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Book", propOrder = {
    "title",
    "author",
    "price",
    "availability"
})
@XmlRootElement(name = "Book")
public class Book implements Serializable {
  @XmlElement(required = true)
  private String title;

  @XmlElement(required = true)
  private String author;

  @XmlElement(required = true)
  private double price;

  @XmlElement(required = true)
  private boolean availability;

  public Book() {
  }

  public Book(String title, String author, double price, boolean availability) {
    this.title = title;
    this.author = author;
    this.price = price;
    this.availability = availability;
  }

  // Getters and setters
  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public String getAuthor() {
    return author;
  }

  public void setAuthor(String author) {
    this.author = author;
  }

  public double getPrice() {
    return price;
  }

  public void setPrice(double price) {
    this.price = price;
  }

  public boolean isAvailability() {
    return availability;
  }

  public void setAvailability(boolean availability) {
    this.availability = availability;
  }
}