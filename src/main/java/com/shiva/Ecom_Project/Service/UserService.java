package com.shiva.Ecom_Project.Service;


import com.shiva.Ecom_Project.Model.User;
import com.shiva.Ecom_Project.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    UserRepo userRepo;

    public User save(User user) {

        return userRepo.save(user);

    }
}
