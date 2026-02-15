package by.tms.storage;

import by.tms.config.PgConnection;
import by.tms.model.HistoryOperation;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class JDBCHistoryStorage {
    private static JDBCHistoryStorage INSTANCE;

    public static JDBCHistoryStorage getInstance() {
        if (Objects.isNull(INSTANCE)) {
            INSTANCE = new JDBCHistoryStorage();
        }

        return INSTANCE;
    }

    public List<HistoryOperation> getHistoryOperations(int limit, int page) {
        List<HistoryOperation> historyOperations = new ArrayList<>();

        try (Connection connection = PgConnection.getConnection()) {
            PreparedStatement statement = connection.prepareStatement("SELECT * FROM history LIMIT ? OFFSET ?");
            statement.setInt(1, limit);
            statement.setInt(2, page == 0 ? 0 : page - 1);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                String type = resultSet.getString("type");
                double number1 = resultSet.getDouble("number1");
                double number2 = resultSet.getDouble("number2");
                double result = resultSet.getDouble("result");

                HistoryOperation historyOperation = new HistoryOperation();

                historyOperation.setA(number1);
                historyOperation.setB(number2);
                historyOperation.setResult(result);
                historyOperation.setType(type);

                historyOperations.add(historyOperation);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return historyOperations;
    }

    public void addOperation(HistoryOperation operation) {
        try(Connection connection = PgConnection.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement("INSERT INTO history(number1, number2, type, result) VALUES(?, ?, ?, ?)", Statement.RETURN_GENERATED_KEYS);

            preparedStatement.setDouble(1, operation.getA());
            preparedStatement.setDouble(2, operation.getB());
            preparedStatement.setString(3, operation.getType());
            preparedStatement.setDouble(4, operation.getResult());

            preparedStatement.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
