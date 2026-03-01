package dao;
import model.Message;
import java.util.ArrayList;
import java.util.List;

public class MessageDao {

    private List<Message> messages = new ArrayList<>();

    public List<Message> getMessagesForUser(int userId) {
        List<Message> result = new ArrayList<>();
        for (Message m : messages) {
            if (m.getUserId() == userId) result.add(m);
        }
        return result;
    }

    public void addMessage(Message message) {
        messages.add(message);
    }
}
