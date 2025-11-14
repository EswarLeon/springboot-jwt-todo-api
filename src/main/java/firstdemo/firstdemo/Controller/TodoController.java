package firstdemo.firstdemo.Controller;
import java.util.List;

import firstdemo.firstdemo.Service.TodoService;
import firstdemo.firstdemo.models.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/todo")
public class TodoController {

    @Autowired
    private TodoService todoService;

    @PostMapping("/create")
    ResponseEntity<Todo> createuser(@RequestBody Todo todo){
        return new ResponseEntity<>(todoService.createTodo(todo), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    Todo getuserbyid(@PathVariable Integer id){
        return todoService.GetTodo(id);
    }

    @GetMapping("/all")
    public List<Todo> getalluser(){
        return todoService.GetAllTodo();
    }

    @DeleteMapping("/{id}")
    String deleteuserbyid(@PathVariable Integer id){
        return todoService.deleteTodo(id);
    }

    @GetMapping("/page")
    ResponseEntity<Page<Todo>> gettodobypagination(@RequestParam int page,@RequestParam int size){
        return new ResponseEntity<>(todoService.paginationTodo(page, size),HttpStatus.OK);
    }


    @GetMapping("/hello")
    String sayHelloWorld(){
        return "Hello";
    }

    @GetMapping("/{id}")
    String Todo(@PathVariable int id){
        return "Todo_id "+id;
    }
    @GetMapping
    String Todor(@RequestParam int id){
        return "Todo_id "+id;
    }
}
