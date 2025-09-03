# GlobalBooks SOA (Service-Oriented Architecture) Project

## Coursework Deliverable - CCS3411 Service-Oriented Architecture

This project implements a comprehensive Service-Oriented Architecture for a global book ordering system, demonstrating key SOA principles including service composition, loose coupling, and interoperability.

## 🏗️ Project Architecture

### Core Services

1. **Catalog Service** - SOAP-based book catalog service
   - Technology: Spring Boot 3.2.0 + JAX-WS
   - Protocol: SOAP/XML
   - Port: 8080
   - Features: Book lookup, inventory management

2. **Orders Service** - REST-based order management service
   - Technology: Spring Boot 3.2.0 + Spring Data JPA
   - Protocol: REST/JSON
   - Port: 8081
   - Features: Order creation, status management, customer order history

3. **BPEL Process** - Business process orchestration
   - Technology: Apache ODE BPEL Engine
   - Purpose: Orchestrates order fulfillment workflow

### Supporting Infrastructure

- **Documentation**: Comprehensive API docs, WSDL definitions, UDDI registry
- **Testing**: Postman collections, SOAP UI tests
- **Deployment**: Docker and Heroku deployment configurations

## 🚀 Quick Start

### Prerequisites

- Java 17 or higher
- Maven 3.6+
- Git

### Running the Services

#### 1. Catalog Service (SOAP)

```bash
cd catalog-service
mvn spring-boot:run
```

The service will start on `http://localhost:8080`

**Test the SOAP service:**
- WSDL: `http://localhost:8080/ws/catalog.wsdl`
- Test endpoint: `http://localhost:8080/ws/catalog`

#### 2. Orders Service (REST)

```bash
cd orders-service
mvn spring-boot:run
```

The service will start on `http://localhost:8081`

**Test the REST service:**
- Health check: `http://localhost:8081/orders/health`
- API base: `http://localhost:8081/orders`

## 📚 API Documentation

### Catalog Service (SOAP)

**Get Book Details:**
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:cat="http://globalbooks.com/catalog">
   <soapenv:Header/>
   <soapenv:Body>
      <cat:GetBookRequest>
         <cat:isbn>978-0-7475-3269-9</cat:isbn>
      </cat:GetBookRequest>
   </soapenv:Body>
</soapenv:Envelope>
```

**Ping Service:**
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:cat="http://globalbooks.com/catalog">
   <soapenv:Header/>
   <soapenv:Body>
      <cat:PingRequest/>
   </soapenv:Body>
</soapenv:Envelope>
```

### Orders Service (REST)

**Create Order:**
```bash
POST /orders
Content-Type: application/json

{
  "customerId": "CUST001",
  "shippingAddress": "123 Main St, City, Country",
  "paymentMethod": "CREDIT_CARD",
  "items": [
    {
      "isbn": "978-0-7475-3269-9",
      "quantity": 2
    }
  ]
}
```

**Get Order:**
```bash
GET /orders/{id}
```

**Update Order Status:**
```bash
PUT /orders/{id}/status?status=CONFIRMED
```

**Get Customer Orders:**
```bash
GET /orders/customer/{customerId}
```

## 🧪 Testing

### Postman Collection
Import the Postman collection from `tests/postman/GlobalBooks-SOA-Collection.json`

### SOAP UI Tests
Use the SOAP UI project in `tests/soap-ui/` for testing the SOAP services

## 🏛️ SOA Principles Demonstrated

1. **Service Autonomy**: Each service operates independently
2. **Loose Coupling**: Services communicate via well-defined interfaces
3. **Service Reusability**: Catalog service can be used by multiple consumers
4. **Interoperability**: SOAP and REST protocols for different service types
5. **Service Discovery**: UDDI registry for service location
6. **Business Process Orchestration**: BPEL for workflow management

## 📁 Project Structure

```
globalbooks-soa/
├── catalog-service/          # SOAP-based catalog service
├── orders-service/           # REST-based order service
├── bpel-process/            # Business process definitions
├── docs/                    # Documentation and schemas
│   ├── API-Documentation/
│   ├── Governance/
│   ├── UDDI/
│   └── WSDL/
├── tests/                   # Test collections and tools
├── deployment/              # Deployment configurations
└── README.md               # This file
```

## 🔧 Configuration

### Catalog Service
- Port: 8080
- Database: In-memory (H2)
- WSDL: Auto-generated from XSD schema

### Orders Service
- Port: 8081
- Database: In-memory (H2)
- External calls: Catalog service integration

## 🚢 Deployment

### Docker
```bash
# Build and run with Docker Compose
docker-compose up --build
```

### Heroku
```bash
# Deploy to Heroku
heroku create your-app-name
git push heroku main
```

## 📊 Monitoring and Health Checks

- **Catalog Service**: `http://localhost:8080/actuator/health`
- **Orders Service**: `http://localhost:8081/orders/health`

## 🎯 Coursework Requirements Fulfilled

✅ **Service Implementation**: Multiple services with different protocols  
✅ **Interoperability**: SOAP and REST service integration  
✅ **Service Composition**: Orders service integrates with catalog service  
✅ **Business Process**: BPEL workflow definitions  
✅ **Documentation**: Comprehensive API and service documentation  
✅ **Testing**: Postman and SOAP UI test suites  
✅ **Deployment**: Multiple deployment strategies  
✅ **Governance**: SOA governance policies and UDDI registry  

## 🤝 Contributing

This is a coursework project for CCS3411 Service-Oriented Architecture.

## 📄 License

Educational project - CCS3411 Coursework

---

**Course**: CCS3411 Service-Oriented Architecture  
**Institution**: [SLTC]  
**Student**: [Tharindu Sampath Balasooriya]  

