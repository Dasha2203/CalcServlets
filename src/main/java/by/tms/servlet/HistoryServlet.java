package by.tms.servlet;

import by.tms.storage.JDBCHistoryStorage;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Optional;

@WebServlet("/history")
public class HistoryServlet extends HttpServlet {
    private static final int DEFAULT_LIMIT = 5;
    private static final int DEFAULT_PAGE = 1;
    JDBCHistoryStorage history  = JDBCHistoryStorage.getInstance();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        int limit = getParameterAsInt(req, "limit", DEFAULT_LIMIT);
        int page = getParameterAsInt(req, "page", DEFAULT_PAGE);

        req.setAttribute("history", history.getHistoryOperations(limit, page));
        req.getRequestDispatcher("/pages/history.jsp").forward(req, res);
    }

    private int getParameterAsInt(HttpServletRequest req, String param, int defaultValue) {
        return Optional.ofNullable(req.getParameter(param))
                .filter(p -> !p.isEmpty())
                .map(Integer::parseInt)
                .orElse(defaultValue);
    }
}
