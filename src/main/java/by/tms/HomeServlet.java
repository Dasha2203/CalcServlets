package by.tms;

import by.tms.history.History;
import by.tms.history.HistoryOperation;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Objects;

@WebServlet("/")
public class HomeServlet extends HttpServlet {
    History history = History.getInstance();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        req.getRequestDispatcher("/pages/home.jsp").forward(req, res);
    }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        req.setAttribute("errorMessage", null);
        req.setAttribute("result", null);
        String pathPage = "/pages/home.jsp";

        try {
            String num1 = req.getParameter("num1");
            String num2 = req.getParameter("num2");
            String typeOperation = req.getParameter("operation");
            System.out.println("num1: " + num1);
            System.out.println("num2: " + num2);
            System.out.println("typeOperation: " + typeOperation);

            if (Objects.isNull(num1) || num1.isEmpty() ||
                    Objects.isNull(num2) || num2.isEmpty()) {
                res.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                req.setAttribute("errorMessage", "Data is invalid");
                req.getRequestDispatcher(pathPage).forward(req, res);
                return;
            }

            double num1Double = Double.parseDouble(num1);
            double num2Double = Double.parseDouble(num2);

            double result = Calculator.calculate(num1Double, num2Double, typeOperation);

            req.setAttribute("result", result);
            res.setStatus(HttpServletResponse.SC_OK);
            history.addOperation(new HistoryOperation(num1Double, num2Double, typeOperation, result));

            System.out.println("his: " + history.getHistoryOperations().size());
            req.getRequestDispatcher(pathPage).forward(req, res);

        } catch (IllegalArgumentException e) {
            res.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            req.setAttribute("errorMessage", e.getMessage());
            req.getRequestDispatcher(pathPage).forward(req, res);

        } catch (Exception e) {
            res.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            req.setAttribute("errorMessage", "Server error");
            req.getRequestDispatcher(pathPage).forward(req, res);
        }

    }
}
