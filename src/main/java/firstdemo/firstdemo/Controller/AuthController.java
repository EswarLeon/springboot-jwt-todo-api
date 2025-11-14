package firstdemo.firstdemo.Controller;

import firstdemo.firstdemo.Repository.Userrepository;
import firstdemo.firstdemo.Service.UserService;
import firstdemo.firstdemo.Utils.JwtUtil;
import firstdemo.firstdemo.models.User;
import org.apache.catalina.security.SecurityConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

@Controller
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private UserService userService;
    @Autowired
    private Userrepository userrepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
        public ResponseEntity<String> registerUser(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        String password = body.get("password");
        password = passwordEncoder.encode(password);
        if(userrepository.findByEmail(email).isPresent()){
            return new ResponseEntity<>("Email Already Registered", HttpStatus.CONFLICT);
        }
        userService.createuser(User.builder().email(email).password(password).build());
        return new ResponseEntity<>("Registered Successfully",HttpStatus.CONTINUE);
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginuser(@RequestBody Map<String, String> body){
        String email = body.get("email");
        String password = body.get("password");
        var userOptional = userrepository.findByEmail(email);
        if(userOptional.isEmpty()){
            return new ResponseEntity<>("User Not Registered", HttpStatus.NOT_FOUND);
        }
        User user = userOptional.get();
        if(!passwordEncoder.matches(password, user.getPassword())){
            return new ResponseEntity<>("Invalid User", HttpStatus.UNAUTHORIZED);
        }
        String token = jwtUtil.generateToken(email);
        return ResponseEntity.ok(Map.of("token", token));
    }



//    @PostMapping("/login")
//    public String userlogin(@RequestBody Map<String , String> body){
//
//    }
}
