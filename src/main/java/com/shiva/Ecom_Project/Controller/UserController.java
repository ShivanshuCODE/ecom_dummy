package com.shiva.Ecom_Project.Controller;


import com.shiva.Ecom_Project.Model.User;
import com.shiva.Ecom_Project.Service.UserService;
import com.shiva.Ecom_Project.Service.jwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @Autowired
    UserService userService;

    @Autowired
    AuthenticationManager authManager;

    @Autowired
    jwtService jwt;

    @Autowired
    PasswordEncoder encoder;

    @PostMapping("/register")
    public ResponseEntity<User> adduser(@RequestBody User user){
        user.setPassword(encoder.encode(user.getPassword()));
        return new ResponseEntity<>(userService.save(user),HttpStatus.OK);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody User user){
        Authentication auth = authManager.authenticate(new UsernamePasswordAuthenticationToken
                (user.getUsername(),user.getPassword()));

        if(auth.isAuthenticated()){
            return new ResponseEntity<>(jwt.generateToken(user.getUsername()), HttpStatus.OK);
        }
        return new ResponseEntity<>("Login Failed", HttpStatus.UNAUTHORIZED);

    }
}
