package com.fevico.MedCare.service;

import com.fevico.MedCare.model.User;
import com.fevico.MedCare.model.UserPrincipal;
import com.fevico.MedCare.repo.AuthRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService implements UserDetailsService {
    @Autowired
    private AuthRepo repo;

    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    public User saveUser(User user){
        user.setPassword(encoder.encode(user.getPassword()));
        return repo.save(user);
    }

    public UserDetails loadUserByUsername(String userName) {
        User user = repo.findByUsername(userName);
        if(user == null){
            System.out.println("User not found");
            throw new UsernameNotFoundException("User not found!");
        }
        return new UserPrincipal(user);
    }

    public List<User> getUsers() {
        return repo.findAll();
    }
}

