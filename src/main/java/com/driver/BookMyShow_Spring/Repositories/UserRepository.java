package com.driver.BookMyShow_Spring.Repositories;

import com.driver.BookMyShow_Spring.Models.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
