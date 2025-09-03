# GlobalBooks SOA Deployment Guide - Heroku

## Overview

This guide explains how to deploy the GlobalBooks SOA services to Heroku, a Platform as a Service (PaaS) that supports Java applications.

## Prerequisites

- Heroku CLI installed
- Git repository set up
- Heroku account created
- Java 17+ and Maven installed locally

## Deployment Steps

### 1. Create Heroku Applications

Create separate applications for each service:

```bash
# Catalog Service
heroku create globalbooks-catalog-service --region eu

# Orders Service
heroku create globalbooks-orders-service --region eu

# Payments Service
heroku create globalbooks-payments-service --region eu

# Shipping Service
heroku create globalbooks-shipping-service --region eu
```

### 2. Configure Buildpacks

Set the Java buildpack for each application:

```bash
# For all services
heroku buildpacks:set heroku/java -a globalbooks-catalog-service
heroku buildpacks:set heroku/java -a globalbooks-orders-service
heroku buildpacks:set heroku/java -a globalbooks-payments-service
heroku buildpacks:set heroku/java -a globalbooks-shipping-service
```

### 3. Configure Environment Variables

Set environment-specific configuration:

```bash
# Catalog Service
heroku config:set SPRING_PROFILES_ACTIVE=prod -a globalbooks-catalog-service
heroku config:set SERVER_PORT=$PORT -a globalbooks-catalog-service

# Orders Service
heroku config:set SPRING_PROFILES_ACTIVE=prod -a globalbooks-orders-service
heroku config:set SERVER_PORT=$PORT -a globalbooks-orders-service
heroku config:set CATALOG_SERVICE_URL=https://globalbooks-catalog-service.herokuapp.com -a globalbooks-orders-service

# Payments Service
heroku config:set SPRING_PROFILES_ACTIVE=prod -a globalbooks-payments-service
heroku config:set SERVER_PORT=$PORT -a globalbooks-payments-service

# Shipping Service
heroku config:set SPRING_PROFILES_ACTIVE=prod -a globalbooks-shipping-service
heroku config:set SERVER_PORT=$PORT -a globalbooks-shipping-service
```

### 4. Add PostgreSQL Add-ons

For production databases:

```bash
# Add PostgreSQL to each service
heroku addons:create heroku-postgresql:mini -a globalbooks-catalog-service
heroku addons:create heroku-postgresql:mini -a globalbooks-orders-service
heroku addons:create heroku-postgresql:mini -a globalbooks-payments-service
heroku addons:create heroku-postgresql:mini -a globalbooks-shipping-service
```

### 5. Add RabbitMQ Add-on

For messaging between services:

```bash
# Add RabbitMQ to messaging services
heroku addons:create cloudamqp:lemur -a globalbooks-payments-service
heroku addons:create cloudamqp:lemur -a globalbooks-shipping-service
```

### 6. Deploy Services

Deploy each service to its respective Heroku application:

```bash
# Catalog Service
cd catalog-service
git add .
git commit -m "Deploy catalog service to Heroku"
git push heroku main

# Orders Service
cd ../orders-service
git add .
git commit -m "Deploy orders service to Heroku"
git push heroku main

# Payments Service
cd ../payments-service
git add .
git commit -m "Deploy payments service to Heroku"
git push heroku main

# Shipping Service
cd ../shipping-service
git add .
git commit -m "Deploy shipping service to Heroku"
git push heroku main
```

### 7. Verify Deployment

Check the status of each service:

```bash
# Check logs
heroku logs --tail -a globalbooks-catalog-service
heroku logs --tail -a globalbooks-orders-service
heroku logs --tail -a globalbooks-payments-service
heroku logs --tail -a globalbooks-shipping-service

# Check status
heroku ps -a globalbooks-catalog-service
heroku ps -a globalbooks-orders-service
heroku ps -a globalbooks-payments-service
heroku ps -a globalbooks-shipping-service
```

## Configuration Files

### Procfile

Each service needs a `Procfile` in its root directory:

```bash
# catalog-service/Procfile
web: java -jar target/catalog-service-1.0.0.war

# orders-service/Procfile
web: java -jar target/orders-service-1.0.0.jar

# payments-service/Procfile
web: java -jar target/payments-service-1.0.0.jar

# shipping-service/Procfile
web: java -jar target/shipping-service-1.0.0.jar
```

### application-prod.properties

Create production profiles for each service:

```properties
# Database Configuration
spring.datasource.url=${DATABASE_URL}
spring.datasource.username=${DATABASE_USERNAME}
spring.datasource.password=${DATABASE_PASSWORD}

# Messaging Configuration
spring.rabbitmq.url=${CLOUDAMQP_URL}

# Service URLs
catalog.service.url=${CATALOG_SERVICE_URL}
orders.service.url=${ORDERS_SERVICE_URL}
```

## Monitoring and Scaling

### 1. Enable Dyno Scaling

```bash
# Scale up for production load
heroku ps:scale web=2 -a globalbooks-catalog-service
heroku ps:scale web=2 -a globalbooks-orders-service
heroku ps:scale web=1 -a globalbooks-payments-service
heroku ps:scale web=1 -a globalbooks-shipping-service
```

### 2. Add Monitoring Add-ons

```bash
# Add New Relic for application monitoring
heroku addons:create newrelic:wayne -a globalbooks-catalog-service
heroku addons:create newrelic:wayne -a globalbooks-orders-service

# Add Papertrail for log management
heroku addons:create papertrail:choklad -a globalbooks-catalog-service
heroku addons:create papertrail:choklad -a globalbooks-orders-service
```

### 3. Set Up Alerts

```bash
# Configure alert thresholds
heroku config:set NEW_RELIC_ALERT_THRESHOLD=200 -a globalbooks-catalog-service
heroku config:set NEW_RELIC_ALERT_THRESHOLD=300 -a globalbooks-orders-service
```

## SSL and Custom Domains

### 1. Enable SSL

```bash
# Enable SSL for all services
heroku certs:auto:enable -a globalbooks-catalog-service
heroku certs:auto:enable -a globalbooks-orders-service
heroku certs:auto:enable -a globalbooks-payments-service
heroku certs:auto:enable -a globalbooks-shipping-service
```

### 2. Add Custom Domains

```bash
# Add custom domains
heroku domains:add catalog.globalbooks.com -a globalbooks-catalog-service
heroku domains:add orders.globalbooks.com -a globalbooks-orders-service
heroku domains:add payments.globalbooks.com -a globalbooks-payments-service
heroku domains:add shipping.globalbooks.com -a globalbooks-shipping-service
```

## Backup and Recovery

### 1. Database Backups

```bash
# Create database backups
heroku pg:backups:capture -a globalbooks-catalog-service
heroku pg:backups:capture -a globalbooks-orders-service
heroku pg:backups:capture -a globalbooks-payments-service
heroku pg:backups:capture -a globalbooks-shipping-service
```

### 2. Download Backups

```bash
# Download backup files
heroku pg:backups:download -a globalbooks-catalog-service
heroku pg:backups:download -a globalbooks-orders-service
heroku pg:backups:download -a globalbooks-payments-service
heroku pg:backups:download -a globalbooks-shipping-service
```

## Troubleshooting

### Common Issues

1. **Build Failures**: Check Java version compatibility
2. **Database Connection**: Verify DATABASE_URL environment variable
3. **Port Binding**: Ensure SERVER_PORT is set to $PORT
4. **Memory Issues**: Scale up dyno size if needed

### Debug Commands

```bash
# View recent logs
heroku logs --tail -a [app-name]

# Check configuration
heroku config -a [app-name]

# Restart application
heroku restart -a [app-name]

# Check dyno status
heroku ps -a [app-name]
```

## Cost Optimization

### 1. Dyno Sizing

- **Development**: hobby dynos ($7/month)
- **Production**: standard-1x dynos ($25/month)
- **High Performance**: standard-2x dynos ($50/month)

### 2. Add-on Optimization

- **Database**: Use mini plan for development, standard for production
- **Messaging**: CloudAMQP lemur plan for development
- **Monitoring**: Free tier add-ons when possible

## Security Considerations

### 1. Environment Variables

- Never commit sensitive data to Git
- Use Heroku config vars for secrets
- Rotate credentials regularly

### 2. Network Security

- Enable SSL for all services
- Use HTTPS for service-to-service communication
- Implement proper authentication and authorization

## Performance Tuning

### 1. JVM Options

```bash
# Set JVM memory options
heroku config:set JAVA_OPTS="-Xmx512m -Xms256m" -a globalbooks-catalog-service
heroku config:set JAVA_OPTS="-Xmx512m -Xms256m" -a globalbooks-orders-service
```

### 2. Connection Pooling

```properties
# Optimize database connections
spring.datasource.hikari.maximum-pool-size=10
spring.datasource.hikari.minimum-idle=5
```

## Support and Resources

- **Heroku Documentation**: https://devcenter.heroku.com/
- **Java on Heroku**: https://devcenter.heroku.com/categories/java
- **Heroku Support**: https://help.heroku.com/

---

**Last Updated**: September 2025  
**Heroku CLI Version**: 7.x+  
**Java Version**: 17+
