# Deployment Guide for Tomcat 11

This guide provides step-by-step instructions for deploying the Catalog Service to Apache Tomcat 11.

## Prerequisites

- **Java**: JDK 17 or higher
- **Tomcat**: Apache Tomcat 11.0.x
- **Maven**: 3.6 or higher (for building)

## Step 1: Build the Application

First, build the WAR file:

```bash
cd catalog-service
mvn clean package -DskipTests
```

This creates `target/catalog-service.war` which contains all necessary dependencies.

## Step 2: Deploy to Tomcat

### Option A: Manual Deployment

1. **Stop Tomcat** (if running):
   ```bash
   # Windows
   %TOMCAT_HOME%\bin\shutdown.bat
   
   # Linux/Mac
   $TOMCAT_HOME/bin/shutdown.sh
   ```

2. **Copy WAR file**:
   ```bash
   copy target\catalog-service.war %TOMCAT_HOME%\webapps\
   ```

3. **Start Tomcat**:
   ```bash
   # Windows
   %TOMCAT_HOME%\bin\startup.bat
   
   # Linux/Mac
   $TOMCAT_HOME/bin/startup.sh
   ```

### Option B: Hot Deployment

1. **Copy WAR file** to `webapps` directory while Tomcat is running
2. Tomcat will automatically detect and deploy the new WAR file
3. Wait for deployment to complete (check logs)

## Step 3: Verify Deployment

### Check Tomcat Status

1. **Access Tomcat Manager**: `http://localhost:8080/manager`
2. **Verify Application**: Look for `catalog-service` in the deployed applications list
3. **Check Status**: Should show "Running" status

### Test Service Endpoints

1. **WSDL**: `http://localhost:8080/catalog-service/catalogservice/catalogservice.wsdl`
2. **Test Page**: `http://localhost:8080/catalog-service/test.html`
3. **Health Check**: Use the test page to verify ping and getBook operations

## Step 4: Configuration (Optional)

### Customize Context Path

If you want to deploy with a different context path:

1. **Rename WAR file**:
   ```bash
   copy target\catalog-service.war %TOMCAT_HOME%\webapps\my-catalog.war
   ```

2. **Update application.properties**:
   ```properties
   server.servlet.context-path=/my-catalog
   ```

3. **Rebuild and redeploy**

### Customize Port

If Tomcat runs on a different port:

1. **Edit Tomcat configuration** (`conf/server.xml`)
2. **Update application.properties**:
   ```properties
   server.port=8080  # This is the application port, not Tomcat port
   ```

## Troubleshooting

### Common Issues

#### 1. ClassNotFoundException: javax.xml.ws.*
**Cause**: Tomcat 11 doesn't include JAX-WS by default
**Solution**: The Spring Boot WAR includes all necessary dependencies

#### 2. 404 Errors
**Check**:
- WAR file is properly deployed
- Context path is correct
- Tomcat is running
- Application deployment completed successfully

#### 3. Port Conflicts
**Solutions**:
- Change Tomcat port in `conf/server.xml`
- Change application port in `application.properties`
- Stop conflicting services

#### 4. Memory Issues
**Solutions**:
- Increase Tomcat memory settings in `bin/setenv.bat` or `bin/setenv.sh`:
  ```bash
  set JAVA_OPTS=-Xms512m -Xmx1024m
  ```

### Logs

**Tomcat Logs**:
- `logs/catalina.out` - Main Tomcat log
- `logs/localhost.log` - Application-specific log
- `logs/catalog-service.log` - Application log (if configured)

**Application Logs**:
- Check console output during startup
- Enable debug logging in `application.properties`

## Performance Tuning

### JVM Settings

Add to `bin/setenv.bat` or `bin/setenv.sh`:

```bash
# Windows
set JAVA_OPTS=-Xms512m -Xmx1024m -XX:+UseG1GC

# Linux/Mac
export JAVA_OPTS="-Xms512m -Xmx1024m -XX:+UseG1GC"
```

### Connection Pooling

For production deployments, consider:
- Database connection pooling
- HTTP connection pooling
- SOAP connection pooling

## Security Considerations

### Production Deployment

1. **Remove Default Applications**:
   - Delete `webapps/manager`
   - Delete `webapps/host-manager`
   - Delete `webapps/examples`

2. **Secure Tomcat**:
   - Change default passwords
   - Use HTTPS
   - Restrict access to management interfaces

3. **Application Security**:
   - Implement authentication
   - Validate SOAP inputs
   - Use HTTPS endpoints

## Monitoring

### Health Checks

- **Ping Endpoint**: `/catalog-service/catalogservice` (pingRequest)
- **WSDL Availability**: Check WSDL endpoint accessibility
- **Response Times**: Monitor SOAP operation performance

### Metrics

Consider adding:
- Spring Boot Actuator for health metrics
- Application performance monitoring
- SOAP message logging

## Rollback

If deployment fails:

1. **Stop Tomcat**
2. **Remove failed deployment**:
   ```bash
   rmdir /s %TOMCAT_HOME%\webapps\catalog-service
   del %TOMCAT_HOME%\webapps\catalog-service.war
   ```
3. **Deploy previous version**
4. **Restart Tomcat**

## Support

For deployment issues:
1. Check Tomcat logs
2. Verify Java version compatibility
3. Ensure all dependencies are included
4. Test with the provided test page
