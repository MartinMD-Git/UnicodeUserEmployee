package org.example.useremployee1.repositories;

import org.example.useremployee1.model.Employee;
import org.example.useremployee1.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {
}
