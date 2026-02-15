package by.tms.servlet;

import by.tms.service.CalculatorService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/")
public class HomeServlet extends HttpServlet {
    String pathPage = "/pages/home.jsp";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        req.getRequestDispatcher(pathPage).forward(req, res);
    }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        req.setAttribute("errorMessage", null);
        req.setAttribute("result", null);

        try {
            String num1 = req.getParameter("num1");
            String num2 = req.getParameter("num2");
            String typeOperation = req.getParameter("operation");

            CalculatorService calculatorService = new CalculatorService();
            double result = calculatorService.calculate(num1, num2, typeOperation);

            req.setAttribute("result", result);
            res.setStatus(HttpServletResponse.SC_OK);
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
