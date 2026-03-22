package com.dev.microservice.salon.userService.domain.repositories;

import com.dev.microservice.salon.userService.domain.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
