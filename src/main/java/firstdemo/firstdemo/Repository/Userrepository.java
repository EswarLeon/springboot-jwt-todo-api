package firstdemo.firstdemo.Repository;

import firstdemo.firstdemo.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface Userrepository extends JpaRepository<User,Integer> {
    Optional<User> findByEmail(String email);
}
