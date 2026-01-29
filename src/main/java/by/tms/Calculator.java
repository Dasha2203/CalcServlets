package by.tms;

import by.tms.operations.Operation;
import by.tms.operations.OperationFactory;

public class Calculator {
    public static double calculate(double a, double b, String operator) {
        Operation operation = OperationFactory.getOperation(operator);

        return operation.calculate(a, b);
    }
}
