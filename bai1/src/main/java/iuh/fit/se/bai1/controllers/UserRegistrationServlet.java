package fit.se.bai1.controllers;

import fit.se.bai1.daos.impl.UserDAOImpl;
import fit.se.bai1.entities.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

import javax.naming.NamingException;
import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@WebServlet(urlPatterns = {"/user"})
public class UserServlet extends HttpServlet {

    private UserDAOImpl dao;
    private Validator validator;

    @Override
    public void init() throws ServletException {
        try {
            dao = new UserDAOImpl();
            ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
            validator = factory.getValidator();
        } catch (NamingException e) {
            throw new ServletException("Không thể khởi tạo UserServlet", e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "form";

        switch (action) {
            case "list":
                showUserList(req, resp);
                break;
            case "form":
            default:
                req.getRequestDispatcher("/views/UserRegistrationForm.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "register";

        switch (action) {
            case "register":
                handleRegister(req, resp);
                break;
            default:
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Yêu cầu không hợp lệ");
        }
    }

    private void handleRegister(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User u = buildUser(req);

        // validate
        Set<ConstraintViolation<User>> results = validator.validate(u);
        if (!results.isEmpty()) {
            List<String> errors = new ArrayList<>();
            for (ConstraintViolation<User> r : results) {
                errors.add(r.getMessage());
            }
            req.setAttribute("errors", errors);
            req.setAttribute("userData", u);
            req.getRequestDispatcher("/views/UserRegistrationForm.jsp").forward(req, resp);
            return;
        }

        try {
            dao.saveUser(u);
            resp.sendRedirect(req.getContextPath() + "/user?action=list");
        } catch (SQLException e) {
            req.setAttribute("errorMessage", "Lỗi CSDL: " + e.getMessage());
            req.getRequestDispatcher("/views/UserRegistrationForm.jsp").forward(req, resp);
        }
    }

    private void showUserList(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            req.setAttribute("users", dao.getAllUsers());
            req.getRequestDispatcher("/views/UserList.jsp").forward(req, resp);
        } catch (SQLException e) {
            req.setAttribute("errorMessage", "Không thể lấy danh sách: " + e.getMessage());
            req.getRequestDispatcher("/views/error.jsp").forward(req, resp);
        }
    }

    private User buildUser(HttpServletRequest req) {
        User u = new User();
        u.setFirstName(req.getParameter("firstName"));
        u.setLastName(req.getParameter("lastName"));
        u.setEmail(req.getParameter("email"));
        u.setPassword(req.getParameter("password"));
        u.setGender(req.getParameter("gender"));

        try {
            int y = Integer.parseInt(req.getParameter("year"));
            int m = Integer.parseInt(req.getParameter("month"));
            int d = Integer.parseInt(req.getParameter("day"));
            u.setBirthday(LocalDate.of(y, m, d));
        } catch (Exception ignored) {
            // để trống -> validator sẽ bắt lỗi
        }
        return u;
    }
}
