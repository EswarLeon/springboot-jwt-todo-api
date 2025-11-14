package firstdemo.firstdemo.Service;

import firstdemo.firstdemo.Repository.TodoRepository;
import firstdemo.firstdemo.models.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TodoService {
    @Autowired
    private TodoRepository todoRepository;

    public Todo createTodo(Todo todo){
        todoRepository.save(todo);
        return todo;
    }

    public  Todo GetTodo(Integer id){
        return todoRepository.findById(id).orElseThrow(() -> new RuntimeException("No Data Found"));
    }

    public List<Todo> GetAllTodo(){
        return todoRepository.findAll();
    }

    public String deleteTodo(Integer id){
        if(todoRepository.existsById(id)){
            todoRepository.deleteById(id);
            return "Deleted";
        }
        else{
            return "No id Found";
        }
    }

    public Page<Todo> paginationTodo(int page, int size){
        return todoRepository.findAll(PageRequest.of(page, size));
    }
}
