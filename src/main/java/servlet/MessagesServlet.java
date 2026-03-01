package servlet;
import dao.UserDao;
import dao.MessageDao;
import model.User;
import model.Message;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;

import java.io.IOException;
import java.io.Writer;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/messages/*")
public class MessagesServlet extends HttpServlet {

    private UserDao userDao = new UserDao();
    private MessageDao messageDao = new MessageDao();
    private Configuration cfg;

    @Override
    public void init() {
        cfg = new Configuration(Configuration.VERSION_2_3_32);
        cfg.setClassForTemplateLoading(MessagesServlet.class, "/templates");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        String path = req.getPathInfo(); // /1
        int id = Integer.parseInt(path.substring(1));
        User user = userDao.findById(id);

        resp.setContentType("text/html");

        Map<String, Object> data = new HashMap<>();
        data.put("user", user);
        data.put("messages", messageDao.getMessagesForUser(id));

        try (Writer out = resp.getWriter()) {
            Template template = cfg.getTemplate("messages.ftl");
            template.process(data, out);
        } catch (TemplateException e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        String path = req.getPathInfo(); // /1
        int id = Integer.parseInt(path.substring(1));

        String msgText = req.getParameter("msg");
        messageDao.addMessage(new Message(id, msgText));

        resp.sendRedirect("/messages/" + id);
    }
}
