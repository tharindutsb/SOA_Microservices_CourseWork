# Catalog Service - Spring Boot SOAP Web Service

This is a Spring Boot-based SOAP web service that provides book catalog functionality. It has been converted from a traditional JAX-WS deployment to use Spring Boot for better compatibility with modern application servers like Tomcat 11.

## Features

- **SOAP Web Service**: Implements JAX-WS endpoints using Spring Web Services
- **Book Catalog**: Provides book information by ISBN
- **Health Check**: Ping endpoint for service monitoring
- **Modern Architecture**: Built with Spring Boot 3.2.0 and Java 17

## Technology Stack

- **Java**: 17
- **Spring Boot**: 3.2.0
- **Spring Web Services**: 4.0.8
- **JAX-WS**: Jakarta XML Web Services API
- **Maven**: Build and dependency management

## Project Structure

```
src/
├── main/
│   ├── java/com/globalbooks/catalog/
│   │   ├── CatalogServiceApplication.java    # Spring Boot main class
│   │   ├── CatalogService.java              # SOAP service implementation
│   │   ├── WebServiceConfig.java            # Web service configuration
│   │   ├── Book.java                        # Book data model
│   │   ├── GetBookRequest.java              # Request DTO
│   │   ├── GetBookResponse.java             # Response DTO
│   │   ├── PingRequest.java                 # Ping request DTO
│   │   └── PingResponse.java                # Ping response DTO
│   ├── resources/
│   │   ├── application.properties           # Spring Boot configuration
│   │   ├── catalog.xsd                      # XML schema definition
│   │   └── static/
│   │       └── test.html                    # Test page for the service
│   └── webapp/                              # Web resources
```

## Building the Project

### Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

### Build Commands

```bash
# Clean and compile
mvn clean compile

# Build WAR file
mvn package -DskipTests

# Clean build
mvn clean package -DskipTests
```

The built WAR file will be located at: `target/catalog-service.war`

## Deployment

### Option 1: Deploy to Tomcat 11 (Recommended)

1. Copy `target/catalog-service.war` to Tomcat's `webapps` directory
2. Start Tomcat
3. Access the service at: `http://localhost:8080/catalog-service/`

### Option 2: Run as Standalone Spring Boot Application

```bash
# Run directly with Maven
mvn spring-boot:run

# Or run the JAR file
java -jar target/catalog-service.jar
```

## Service Endpoints

### WSDL
- **URL**: `/catalog-service/catalogservice/catalogservice.wsdl`
- **Description**: Web Service Description Language document

### SOAP Endpoints

#### Ping Service
- **Operation**: `pingRequest`
- **SOAP Action**: `http://globalbooks.com/catalog/pingRequest`
- **Purpose**: Health check and connectivity test

#### Get Book Service
- **Operation**: `getBookRequest`
- **SOAP Action**: `http://globalbooks.com/catalog/getBookRequest`
- **Purpose**: Retrieve book information by ISBN
- **Parameters**: `isbn` (string)

## Testing the Service

### Web Interface
Access the test page at: `/catalog-service/test.html`

### SOAP Client Testing
Use tools like:
- **SoapUI**: Professional SOAP testing tool
- **Postman**: Modern API testing with SOAP support
- **cURL**: Command-line SOAP requests

### Sample SOAP Request (Get Book)

```xml
<?xml version="1.0" encoding="UTF-8"?>
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/" 
               xmlns:catalog="http://globalbooks.com/catalog">
    <soap:Body>
        <catalog:getBookRequest>
            <catalog:isbn>9780134685991</catalog:isbn>
        </catalog:getBookRequest>
    </soap:Body>
</soap:Envelope>
```

### Sample SOAP Request (Ping)

```xml
<?xml version="1.0" encoding="UTF-8"?>
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/" 
               xmlns:catalog="http://globalbooks.com/catalog">
    <soap:Body>
        <catalog:pingRequest/>
    </soap:Body>
</soap:Envelope>
```

## Configuration

### Application Properties

The service can be configured via `application.properties`:

```properties
# Server configuration
server.port=8080
server.servlet.context-path=/catalog-service

# Logging
logging.level.com.globalbooks.catalog=DEBUG
logging.level.org.springframework.ws=DEBUG

# Spring Web Services
spring.webservices.path=/catalogservice
```

### Customization

- **Port**: Change `server.port` to run on a different port
- **Context Path**: Modify `server.servlet.context-path` for different deployment paths
- **Logging**: Adjust logging levels for development/production

## Troubleshooting

### Common Issues

1. **Port Already in Use**
   - Change `server.port` in `application.properties`
   - Or stop the conflicting service

2. **Class Not Found Errors**
   - Ensure all dependencies are properly included
   - Check Maven build output for missing dependencies

3. **SOAP Parsing Errors**
   - Verify XML schema compliance
   - Check namespace declarations in SOAP requests

### Logs

Enable debug logging to troubleshoot issues:
```properties
logging.level.com.globalbooks.catalog=DEBUG
logging.level.org.springframework.ws=DEBUG
```

## Development

### Adding New Operations

1. Define the operation in `catalog.xsd`
2. Create request/response DTOs
3. Add the method to `CatalogService.java`
4. Annotate with `@PayloadRoot`

### Modifying Data Models

1. Update the XSD schema
2. Regenerate Java classes if using JAXB generation
3. Update service implementation accordingly

## Security Considerations

- The service currently runs without authentication
- Consider adding Spring Security for production deployments
- Implement input validation for all SOAP requests
- Use HTTPS in production environments

## Performance Optimization

- Enable connection pooling for database operations
- Implement caching for frequently accessed data
- Monitor memory usage and JVM tuning
- Consider async processing for long-running operations

## Support

For issues or questions:
1. Check the logs for error details
2. Verify configuration settings
3. Test with the provided test page
4. Review Spring Boot and Spring Web Services documentation
