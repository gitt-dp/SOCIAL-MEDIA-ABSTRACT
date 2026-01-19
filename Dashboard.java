package Social;

import java.util.*;

public class Dashboard {
    private List<User> users;
    private List<Post> posts;

    public Dashboard() {
        users = new ArrayList<>();
        posts = new ArrayList<>();
    }

    public void registerUser(User user) {
        users.add(user);
    }
}
