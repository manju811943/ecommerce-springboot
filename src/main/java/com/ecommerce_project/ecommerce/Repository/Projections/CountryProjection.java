package com.ecommerce_project.ecommerce.Repository.Projections;
import com.ecommerce_project.ecommerce.Entity.Country;
import org.springframework.data.rest.core.config.Projection;

@Projection(name = "inlineCountryId", types = Country.class)
public interface CountryProjection {
    int getId();
    String getCode();
    String getName();
}
