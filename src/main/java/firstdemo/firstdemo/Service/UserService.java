package firstdemo.firstdemo.Service;

import firstdemo.firstdemo.Repository.Userrepository;
import firstdemo.firstdemo.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private Userrepository userrepository;

    public User createuser(User user){
        userrepository.save(user);
        return user;
    }

    public User getusernyid(Integer id){
        return userrepository.findById(id).orElseThrow(() -> new RuntimeException("Not Found"));

    }
}
