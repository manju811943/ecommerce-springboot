package com.ecommerce_project.ecommerce.Controller;

import com.ecommerce_project.ecommerce.Entity.Login;
import com.ecommerce_project.ecommerce.Response.APIResponse;
import com.ecommerce_project.ecommerce.Service.JWTService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class LoginController {

    @Autowired
    private JWTService jwtService;

    private static final Logger logger = LoggerFactory.getLogger(ProductController.class);

    @PostMapping("/login")
    public ResponseEntity<APIResponse<String>> getLogin(@RequestBody Login login){
        String jwtToken = this.jwtService.generateToken(login);
        APIResponse apiResponse = new APIResponse();
        apiResponse.setStatus(200);
        apiResponse.setData(jwtToken);
        apiResponse.setMessage("Login successfull!");
        return ResponseEntity.ok(apiResponse);
    }


}
