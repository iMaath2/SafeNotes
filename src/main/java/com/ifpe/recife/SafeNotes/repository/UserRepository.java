package com.ifpe.recife.SafeNotes.repository;

import com.ifpe.recife.SafeNotes.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}