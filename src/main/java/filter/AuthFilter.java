package filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebFilter("/*")
public class AuthFilter implements Filter {

    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

        boolean loggedIn = false;
        if (request.getCookies() != null) {
            for (Cookie c : request.getCookies()) {
                if ("user".equals(c.getName())) {
                    loggedIn = true;
                    break;
                }
            }
        }

        if (!loggedIn && !request.getRequestURI().endsWith("/login")) {
            response.sendRedirect("/login");
            return;
        }

        chain.doFilter(req, res);
    }
}

