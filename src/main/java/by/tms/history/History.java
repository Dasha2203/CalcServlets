package by.tms.history;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class History {
    final private List<HistoryOperation> historyOperations = new ArrayList<>();
    private static History instance;

    private History() {};

    public static History getInstance() {
        if (Objects.isNull(instance)) {
            instance = new History();
        }

        return History.instance;
    }

    public List<HistoryOperation> getHistoryOperations() {
        return historyOperations;
    }

    public void addOperation(HistoryOperation operation) {
        historyOperations.add(operation);
    }
}
