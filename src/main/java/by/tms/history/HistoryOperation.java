package by.tms.history;

public class HistoryOperation {
    private double a;
    private double b;
    private double result;
    private String type;

    public HistoryOperation(double a, double b, String type, double result) {
        this.a = a;
        this.b = b;
        this.type = type;
        this.result = result;
    }

    public double getA() {
        return a;
    }

    public void setA(double a) {
        this.a = a;
    }

    public double getB() {
        return b;
    }

    public void setB(double b) {
        this.b = b;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setResult(double result) {
        this.result = result;
    }

    public double getResult() {
        return result;
    }

    @Override
    public String toString() {
        return "a: " + this.a + "\n" +
                "b: " + this.b + "\n" +
                "operation: " + this.type + "\n" +
                "result: " + this.result + "\n";

    }
}
