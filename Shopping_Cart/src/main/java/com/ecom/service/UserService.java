package com.ecom.service;

import com.ecom.entity.User;
import com.ecom.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User saveUser(User user) {
        return userRepository.save(user);
    }
    
    public User loginUser(String email, String password) {
        return userRepository.findByEmailAndPassword(email, password);
    }
    
    public boolean checkEmail(String email) {
        return userRepository.findByEmail(email) != null;
    }
}
