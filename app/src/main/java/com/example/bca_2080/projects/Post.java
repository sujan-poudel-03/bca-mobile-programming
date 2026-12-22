package com.example.bca_2080.projects;

import com.google.firebase.Timestamp;
import java.util.List;

public class Post {
    private String content;
    private List<String> tags;
    private String authorId;
    private String authorName;
    private Timestamp createdAt;

    public Post() {
        // Required empty constructor for Firestore
    }

    public Post(String content, List<String> tags, String authorId, String authorName) {
        this.content = content;
        this.tags = tags;
        this.authorId = authorId;
        this.authorName = authorName;
    }

    public String getContent() { return content; }
    public List<String> getTags() { return tags; }
    public String getAuthorId() { return authorId; }
    public String getAuthorName() { return authorName; }
    public Timestamp getCreatedAt() { return createdAt; }
}
