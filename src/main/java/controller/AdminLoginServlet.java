package controller;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/AdminLoginServlet")
public class AdminLoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String suppliedPin = req.getParameter("pin");
        String suppliedPassword = req.getParameter("password");
        String configuredPin = System.getenv("AIRPORT_ADMIN_PIN");
        String configuredPassword = System.getenv("AIRPORT_ADMIN_PASSWORD");

        if (isBlank(configuredPin) || isBlank(configuredPassword)) {
            req.setAttribute("error", "Administrator login is not configured.");
            res.setStatus(HttpServletResponse.SC_SERVICE_UNAVAILABLE);
            req.getRequestDispatcher("/loginAdmin.jsp").forward(req, res);
            return;
        }

        if (matches(configuredPin, suppliedPin) && matches(configuredPassword, suppliedPassword)) {
            HttpSession session = req.getSession(true);
            req.changeSessionId();
            session.setAttribute("admin", true);

            res.sendRedirect(req.getContextPath() + "/adminDashboard.jsp");
        }
        else {
            req.setAttribute("error", "Invalid PIN or Password");
            req.getRequestDispatcher("/loginAdmin.jsp").forward(req, res);
        }
    }

    private static boolean matches(String expected, String supplied) {
        if (supplied == null) {
            return false;
        }
        return MessageDigest.isEqual(
                expected.getBytes(StandardCharsets.UTF_8),
                supplied.getBytes(StandardCharsets.UTF_8));
    }

    private static boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
