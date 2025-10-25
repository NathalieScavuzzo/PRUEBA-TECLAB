package com.example.demo.repository;

import com.example.demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

// JpaRepository<Tipo de Entidad, Tipo de ID>
public interface UserRepository extends JpaRepository<User, Long> {

    // Este método es crucial para el login, Spring lo implementa automáticamente
    Optional<User> findByUsername(String username);
}