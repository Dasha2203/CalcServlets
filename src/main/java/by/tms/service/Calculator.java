package by.tms.service;

import by.tms.model.operations.Operation;
import by.tms.model.operations.OperationFactory;

public class Calculator {
    public static double calculate(double a, double b, String operator) {
        Operation operation = OperationFactory.getOperation(operator);

        return operation.calculate(a, b);
    }
}
