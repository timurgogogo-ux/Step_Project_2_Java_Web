package model;

public class Message {
    private int userId;
    private String text;

    public Message(int userId, String text) {
        this.userId = userId;
        this.text = text;
    }

    public int getUserId() { return userId; }
    public String getText() { return text; }
}
