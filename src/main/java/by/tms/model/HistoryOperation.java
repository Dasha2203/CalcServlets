package by.tms.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class HistoryOperation {
    private int id;
    private double a;
    private double b;
    private double result;
    private String type;
}
