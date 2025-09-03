@echo off
echo ========================================
echo GlobalBooks SOA - Service Startup
echo ========================================
echo.
echo Starting Catalog Service (SOAP) on port 8080...
echo Starting Orders Service (REST) on port 8081...
echo.
echo Press Ctrl+C to stop all services
echo.

start "Catalog Service" cmd /k "cd catalog-service && mvn spring-boot:run"
timeout /t 5 /nobreak >nul

start "Orders Service" cmd /k "cd orders-service && mvn spring-boot:run"

echo.
echo Services are starting up...
echo.
echo Catalog Service (SOAP): http://localhost:8080
echo - WSDL: http://localhost:8080/ws/catalog.wsdl
echo.
echo Orders Service (REST): http://localhost:8081
echo - Health: http://localhost:8081/orders/health
echo.
echo Both services will open in separate command windows.
echo Close those windows to stop the services.
echo.
pause
