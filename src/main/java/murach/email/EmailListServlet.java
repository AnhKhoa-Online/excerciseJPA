package murach.email;

import murach.business.User;
import murach.data.UserDB;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class EmailListServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("user", new User());
        request.setAttribute("message", "");
        request.getRequestDispatcher("/index.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String url = "/index.jsp";
        String action = request.getParameter("action");
        String message = "";

        if ("add".equals(action)) {
            String firstName = trim(request.getParameter("firstName"));
            String lastName = trim(request.getParameter("lastName"));
            String email = trim(request.getParameter("email"));
            User user = new User(
                    firstName,
                    lastName,
                    email);

            if (firstName.isEmpty() || lastName.isEmpty() || email.isEmpty()) {
                message = "Please enter your email address, first name, and last name.";
            } else {
                try {
                    if (UserDB.emailExists(user.getEmail())) {
                        message = "This email address already exists. Please enter another email address.";
                    } else {
                        UserDB.insert(user);
                        url = "/thanks.jsp";
                    }
                } catch (RuntimeException e) {
                    getServletContext().log("Could not process the email list request.", e);
                    message = "We could not save your information. Please try again later.";
                }
            }
            request.setAttribute("user", user);
            request.setAttribute("message", message);
        } else {
            request.setAttribute("user", new User());
            request.setAttribute("message", "");
        }

        request.getRequestDispatcher(url).forward(request, response);
    }

    private String trim(String value) {
        return value == null ? "" : value.trim();
    }
}
