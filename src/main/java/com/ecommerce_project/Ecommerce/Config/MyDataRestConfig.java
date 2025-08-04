package com.ecommerce_project.Ecommerce.Config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;
import org.springframework.data.rest.webmvc.config.RepositoryRestConfigurer;
import org.springframework.http.HttpMethod;

import com.ecommerce_project.Ecommerce.Entity.Product;

@Configuration
public class MyDataRestConfig implements RepositoryRestConfigurer {



//public void configureRepositoryRestConfiguration(RepositoryRestConfiguration config) {
//// Disable POST and PUT for a specific entity, e.g., Product.class
//config.getExposureConfiguration()
//        .forDomainType(Product.class)
//.withItemExposure((metadata, httpMethods) -> httpMethods.disable(HttpMethod.PUT, HttpMethod.POST))
//.withCollectionExposure((metadata, httpMethods) -> httpMethods.disable(HttpMethod.POST));
//}


}
