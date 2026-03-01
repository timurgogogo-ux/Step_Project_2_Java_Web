package servlet;
import dao.UserDao;
import model.User;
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

@WebServlet("/users")
public class UsersServlet extends HttpServlet {

    private UserDao userDao = new UserDao();
    private Configuration cfg;

    @Override
    public void init() {
        cfg = new Configuration(Configuration.VERSION_2_3_32);
        cfg.setClassForTemplateLoading(UsersServlet.class, "/templates");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        User user = userDao.nextUser();
        req.getSession().setAttribute("currentUser", user);

        resp.setContentType("text/html");

        Map<String, Object> data = new HashMap<>();
        data.put("user", user);

        try (Writer out = resp.getWriter()) {
            Template template = cfg.getTemplate("users.ftl");
            template.process(data, out);
        } catch (TemplateException e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        String action = req.getParameter("action");
        User user = (User) req.getSession().getAttribute("currentUser");

        if ("yes".equals(action)) {
            userDao.like(user);
        }

        resp.sendRedirect("/users");
    }
}
