package com.ambro.space.repository;

import com.ambro.space.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Optional;

@RequestMapping
public interface UserRepository extends JpaRepository<AppUser, String>{

    Optional<AppUser> findByEmail(String username);
}
