
import java.io.Serializable;

public abstract class User implements Serializable {
    private static final long serialVersionUID = 1L;//serll num for object 
    private String username;
    private String password;
    private String role;

    public User(String username, String password, String role) {//constrcto 
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public String getUsername() {//set / get for user name 
        return username;
    }

    public void setUsername(String username) {//set/get
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {//not have seter becouse it have sirla obj
        return role;
    }

    @Override
    public String toString() {//creat user name pss and roule 
        return "User{" +
                "username='" + username + '\'' +
                ", role='" + role + '\'' +
                '}';
    }
}
