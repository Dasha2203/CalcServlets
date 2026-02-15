package by.tms.model.operations;

public class OperationFactory {
    public static Operation getOperation(String type) {
        return switch (type) {
            case "multi" -> new Multiplication();
            case "add" -> new Addition();
            case "div" -> new Division();
            case "subtr" -> new Subtraction();
            default -> throw new IllegalArgumentException();
        };
    }
}
