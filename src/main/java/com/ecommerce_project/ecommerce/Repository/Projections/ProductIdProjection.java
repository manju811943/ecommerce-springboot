package com.ecommerce_project.ecommerce.Repository.Projections;
import com.ecommerce_project.ecommerce.Entity.Product;
import org.springframework.data.rest.core.config.Projection;

import java.util.Date;

@Projection(name = "inlineProductId", types = Product.class)
public interface ProductIdProjection {
    int getId();
    String getsku();
    String getName();
    String getDescription();
    Float getUnitPrice();
    String getImageUrl();
    Boolean getActive();
    int getUnitsInStock();
    Date getDateCreated();
    Date getLastUpdated();
}
