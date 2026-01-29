package by.tms;

import by.tms.history.History;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/history")
public class HistoryServlet extends HttpServlet {
    History history  = History.getInstance();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        System.out.println("history: " + history.getHistoryOperations().size());
        req.setAttribute("history", history.getHistoryOperations());
        req.getRequestDispatcher("/pages/history.jsp").forward(req, res);
    }
}
