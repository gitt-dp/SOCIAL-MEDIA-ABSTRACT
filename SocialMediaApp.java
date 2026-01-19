package Social;

public class SocialMediaApp {
    public static void main(String[] args) {
        Dashboard dashboard = new Dashboard();

        User user1 = new User("Alice", "alice@example.com");
        User user2 = new User("Bob", "bob@example.com");
        Admin admin = new Admin("Admin", "admin@example.com");

        dashboard.registerUser(user1);
        dashboard.registerUser(user2);
        dashboard.registerUser(admin);

        user1.createPost("Hello World!");
        user2.likePost(user1.posts.get(0));
        user2.commentOnPost(user1.posts.get(0), "Nice post!");

        admin.deletePost(user1.posts.get(0));
    }
}
