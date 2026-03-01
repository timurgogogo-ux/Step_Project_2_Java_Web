package dao;
import model.User;
import java.util.ArrayList;
import java.util.List;

public class UserDao {

    private List<User> users = List.of(
            new User(1, "Anna", "https://randomuser.me/api/portraits/women/1.jpg"),
            new User(2, "Olga", "https://randomuser.me/api/portraits/women/2.jpg"),
            new User(3, "Kate", "https://randomuser.me/api/portraits/women/3.jpg"),
            new User(4, "Maria", "https://randomuser.me/api/portraits/women/4.jpg")
    );

    private int index = 0;
    private List<User> liked = new ArrayList<>();

    public User nextUser() {
        User user = users.get(index);
        index = (index + 1) % users.size();
        return user;
    }

    public void like(User user) {
        liked.add(user);
    }

    public List<User> getLiked() {
        return liked;
    }

    public User findById(int id) {
        return users.stream().filter(u -> u.getId() == id).findFirst().orElse(null);
    }
}

