package com.ecommerce_project.ecommerce.Repository;

import com.ecommerce_project.ecommerce.Repository.Projections.CountryProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import com.ecommerce_project.ecommerce.Entity.Country;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.web.bind.annotation.CrossOrigin;


@RepositoryRestResource(path = "countries", excerptProjection = CountryProjection.class)
public interface CountryRepository extends JpaRepository<Country, Long> {}


