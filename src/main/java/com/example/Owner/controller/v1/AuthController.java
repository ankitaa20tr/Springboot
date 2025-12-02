package com.example.Owner.controller.v1;

import com.example.Owner.models.User;
import com.example.Owner.service.UserService;
import com.example.Owner.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    // register api --> username & password
    @Autowired
    private VehicleService vehicleService;

    @PostMapping("/register")
    public User registerUser(@RequestBody User user) {
        return UserService.regiserUser( user().getUsername(), user().getPassword(), user().getRole());
    }

}
