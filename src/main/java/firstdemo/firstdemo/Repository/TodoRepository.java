package firstdemo.firstdemo.Repository;

import firstdemo.firstdemo.models.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<Todo, Integer> {
}
