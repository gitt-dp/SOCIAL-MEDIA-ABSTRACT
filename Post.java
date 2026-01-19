package Social;

import java.util.*;

public class Post {
    private static int idCounter = 1;
    private int id;
    private User author;
    private String content;
    private List<Comment> comments;
    private List<User> likes;

    public Post(User author, String content) {
        this.id = idCounter++;
        this.author = author;
        this.content = content;
        this.comments = new ArrayList<>();
        this.likes = new ArrayList<>();
    }

    public void addLike(User user) {
        likes.add(user);
        System.out.println(user.name + " liked the post: " + content);
    }

    public void addComment(Comment comment) {
        comments.add(comment);
        System.out.println(comment.getAuthor().name + " commented: " + comment.getText());
    }

    public String getContent() {
        return content;
    }
}

