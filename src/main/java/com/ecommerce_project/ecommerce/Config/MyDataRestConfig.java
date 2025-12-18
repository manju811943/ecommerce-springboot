package com.ecommerce_project.ecommerce.Config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.rest.webmvc.config.RepositoryRestConfigurer;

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
