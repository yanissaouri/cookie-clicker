package com.cookieClicker.backend.repository;

import com.cookieClicker.backend.model.User;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<User, Long> {
}