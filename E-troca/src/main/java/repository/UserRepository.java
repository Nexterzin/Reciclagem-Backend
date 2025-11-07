package repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import entity.User;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    // Método para o Spring Security (e UserService) encontrar o usuário pelo email
    Optional<User> findByEmail(String email);
}