package com.ecommerce_project.Ecommerce.Controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.ecommerce_project.Ecommerce.Entity.Login;
import com.ecommerce_project.Ecommerce.Service.JWTService;



@RestController
public class LoginController {

    @Autowired
    private JWTService jwtService;

    private static final Logger logger = LoggerFactory.getLogger(ProductController.class);

    @PostMapping("/login")
    public String getLogin(@RequestBody Login login){
        logger.info("login details=> {}", login);
        String jwtToken = this.jwtService.generateToken(login);
		return jwtToken;
    }


}
