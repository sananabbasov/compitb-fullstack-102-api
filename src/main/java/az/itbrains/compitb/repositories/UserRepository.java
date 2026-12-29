package az.itbrains.compitb.repositories;

import az.itbrains.compitb.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String username);
}
