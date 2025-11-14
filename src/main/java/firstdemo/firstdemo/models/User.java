package firstdemo.firstdemo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;

@Entity
@Table(name = "UserTable")
public class User {
    @Id
    @GeneratedValue
    private Integer id;
    @Email
    private String email;
    private String password;

    // 🔹 Empty Constructor
    public User() {
    }

    // 🔹 Parameterized Constructor
    public User(Integer id, String email, String password) {
        this.id = id;
        this.email = email;
        this.password = password;
    }

    // 🔹 Getters and Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // 🔹 Manual Builder Pattern
    public static class Builder {
        private Integer id;
        private String email;
        private String password;

        public Builder id(Integer id) {
            this.id = id;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder password(String password) {
            this.password = password;
            return this;
        }

        public User build() {
            return new User(id, email, password);
        }
    }

    // 🔹 Static method to call builder
    public static Builder builder() {
        return new Builder();
    }
}        
