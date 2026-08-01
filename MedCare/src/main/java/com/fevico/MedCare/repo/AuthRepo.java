package com.fevico.MedCare.repo;

import com.fevico.MedCare.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthRepo extends JpaRepository<User, Integer> {
    User findByUsername(String username);
}
