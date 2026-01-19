package Social;

public interface UserActions {
    void createPost(String content);
    void likePost(Post post);
    void commentOnPost(Post post, String comment);
}
