package com.globalbooks.catalog;

import org.springframework.stereotype.Component;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
@Endpoint
public class CatalogService {

  private static final Logger logger = LoggerFactory.getLogger(CatalogService.class);
  private static final String NAMESPACE_URI = "http://globalbooks.com/catalog";

  public CatalogService() {
    logger.info("CatalogService endpoint initialized with namespace: {}", NAMESPACE_URI);
  }

  @PayloadRoot(namespace = NAMESPACE_URI, localPart = "pingRequest")
  @ResponsePayload
  public PingResponse ping(@RequestPayload PingRequest request) {
    logger.info("ping called");
    PingResponse response = new PingResponse();
    response.setMessage("CatalogService is alive!");
    logger.info("ping response: {}", response.getMessage());
    return response;
  }

  @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getBookRequest")
  @ResponsePayload
  public GetBookResponse getBook(@RequestPayload GetBookRequest request) {
    logger.info("getBook called with ISBN: {}", request.getIsbn());
    // Simulate database lookup
    Book book;
    if ("9780134685991".equals(request.getIsbn())) {
      book = new Book("Effective Java", "Joshua Bloch", 55.00, true);
    } else if ("9780596009205".equals(request.getIsbn())) {
      book = new Book("Head First Design Patterns", "Eric Freeman", 45.00, true);
    } else {
      book = new Book("Unknown", "N/A", 0.0, false);
    }

    GetBookResponse response = new GetBookResponse();
    response.setBook(book);
    logger.info("getBook response: {}", book.getTitle());
    return response;
  }
}