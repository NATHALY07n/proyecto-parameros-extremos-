package com.parametros.extremos.tourismadmin.repository;

import com.parametros.extremos.tourismadmin.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Find user by username for authentication/lookup
    java.util.Optional<User> findByUsername(String username);
}