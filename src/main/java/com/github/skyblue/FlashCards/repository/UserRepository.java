package com.github.skyblue.FlashCards.repository;

import com.github.skyblue.FlashCards.entity.User;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<User, Integer> {
  User findByUsername(String username);
}
