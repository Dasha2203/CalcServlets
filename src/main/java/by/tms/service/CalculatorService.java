package by.tms.service;

import by.tms.model.HistoryOperation;
import by.tms.storage.JDBCHistoryStorage;

public class CalculatorService {
    final JDBCHistoryStorage history = JDBCHistoryStorage.getInstance();

    public double calculate(String num1, String num2, String typeOperation) {

        if (num1 == null || num1.isEmpty() ||
                num2 == null || num2.isEmpty()) {
            throw new IllegalArgumentException("Data is invalid");
        }

        double a = Double.parseDouble(num1);
        double b = Double.parseDouble(num2);

        double result = Calculator.calculate(a, b, typeOperation);

        HistoryOperation historyOperation = new HistoryOperation();

        historyOperation.setA(a);
        historyOperation.setB(b);
        historyOperation.setType(typeOperation);
        historyOperation.setResult(result);

        history.addOperation(historyOperation);

        return result;
    }
}
