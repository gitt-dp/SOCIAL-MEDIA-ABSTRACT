package Social;
public class Admin extends User implements AdminActions {
    public Admin(String name, String email) {
        super(name, email);
    }

    @Override
    public void deletePost(Post post) {  // Make sure method signature matches AdminActions
        System.out.println("Admin " + name + " deleted post: " + post.getContent());
    }

    @Override
    public void manageUsers(User user) {  // Ensure this matches the interface
        System.out.println("Admin " + name + " managed user: " + user.name);
    }
}
