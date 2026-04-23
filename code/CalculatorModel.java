public class CalculatorModel {

    public double calculate(double a, double b, String operator) {
        switch (operator) {
            case "+":
                return a + b;
            case "-":
                return a - b;
            case "*":
                return a * b;
            case "/":
                if (b == 0) throw new ArithmeticException("0-ге бөлуге болмайды");
                return a / b;
            default:
                return 0;
        }
    }
}