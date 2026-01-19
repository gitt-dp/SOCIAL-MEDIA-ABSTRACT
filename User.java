package Social;

import java.util.*;

public class User implements UserActions {
    protected String name;
    protected String email;
    protected List<Post> posts;
    protected List<User> followers;

    public User(String name, String email) {
        this.name = name;
        this.email = email;
        this.posts = new ArrayList<>();
        this.followers = new ArrayList<>();
    }

    public void follow(User user) {
        user.followers.add(this);
        System.out.println(this.name + " followed " + user.name);
    }

    @Override
    public void createPost(String content) {
        Post post = new Post(this, content);
        posts.add(post);
        System.out.println(name + " created a post: " + content);
    }

    @Override
    public void likePost(Post post) {
        post.addLike(this);
    }

    @Override
    public void commentOnPost(Post post, String comment) {
        post.addComment(new Comment(this, comment));
    }
}
