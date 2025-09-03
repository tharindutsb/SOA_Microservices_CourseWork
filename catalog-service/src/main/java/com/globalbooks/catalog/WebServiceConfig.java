package com.globalbooks.catalog;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.ws.config.annotation.EnableWs;
import org.springframework.ws.config.annotation.WsConfigurerAdapter;
import org.springframework.ws.transport.http.MessageDispatcherServlet;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.SimpleXsdSchema;
import org.springframework.xml.xsd.XsdSchema;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@EnableWs
@Configuration
public class WebServiceConfig extends WsConfigurerAdapter {

    private static final Logger logger = LoggerFactory.getLogger(WebServiceConfig.class);

    @Bean
    public ServletRegistrationBean<MessageDispatcherServlet> messageDispatcherServlet(
            ApplicationContext applicationContext) {
        logger.info("Creating MessageDispatcherServlet bean");
        MessageDispatcherServlet servlet = new MessageDispatcherServlet();
        servlet.setApplicationContext(applicationContext);
        servlet.setTransformWsdlLocations(true);
        ServletRegistrationBean<MessageDispatcherServlet> registration = new ServletRegistrationBean<>(servlet,
                "/catalogservice/*");
        logger.info("MessageDispatcherServlet registered at /catalogservice/*");
        return registration;
    }

    @Bean(name = "catalogservice")
    public DefaultWsdl11Definition defaultWsdl11Definition(XsdSchema catalogSchema) {
        logger.info("Creating WSDL definition bean");
        DefaultWsdl11Definition wsdl11Definition = new DefaultWsdl11Definition();
        wsdl11Definition.setPortTypeName("CatalogPort");
        wsdl11Definition.setLocationUri("/catalogservice");
        wsdl11Definition.setTargetNamespace("http://globalbooks.com/catalog");
        wsdl11Definition.setSchema(catalogSchema);
        logger.info("WSDL definition created");
        return wsdl11Definition;
    }

    @Bean
    public XsdSchema catalogSchema() {
        logger.info("Creating catalog schema bean");
        XsdSchema schema = new SimpleXsdSchema(new ClassPathResource("catalog.xsd"));
        logger.info("Catalog schema created");
        return schema;
    }
}
