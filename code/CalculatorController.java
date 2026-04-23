import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class CalculatorController {

    private CalculatorView view;
    private CalculatorModel model;

    private double num1 = 0;
    private String operator = "";

    public CalculatorController(CalculatorView view, CalculatorModel model) {
        this.view = view;
        this.model = model;

        addListeners();
    }

    private void addListeners() {

        for (int i = 0; i < 10; i++) {
            int num = i;
            view.numberButtons[i].addActionListener(e -> {
                view.display.setText(view.display.getText() + num);
            });
        }

        view.addBtn.addActionListener(e -> setOperator("+"));
        view.subBtn.addActionListener(e -> setOperator("-"));
        view.mulBtn.addActionListener(e -> setOperator("*"));
        view.divBtn.addActionListener(e -> setOperator("/"));

        view.eqBtn.addActionListener(e -> calculate());

        view.clearBtn.addActionListener(e -> {
            view.display.setText("");
            num1 = 0;
            operator = "";
        });
    }

    private void setOperator(String op) {
        num1 = Double.parseDouble(view.display.getText());
        operator = op;
        view.display.setText("");
    }

    private void calculate() {
        double num2 = Double.parseDouble(view.display.getText());
        double result = model.calculate(num1, num2, operator);
        view.display.setText(String.valueOf(result));
    }
}