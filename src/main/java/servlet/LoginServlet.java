package servlet;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        resp.setContentType("text/html");
        resp.getWriter().println("""
            <html>
            <head>
            <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
            </head>
            <body class="p-5">
            <form method="post" class="container">
                <input name="user" class="form-control mb-2" placeholder="Username"/>
                <button class="btn btn-primary">Login</button>
            </form>
            </body>
            </html>
        """);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        Cookie cookie = new Cookie("user", req.getParameter("user"));
        resp.addCookie(cookie);
        resp.sendRedirect("/users");
    }
}



