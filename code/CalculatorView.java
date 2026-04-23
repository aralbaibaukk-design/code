import javax.swing.*;
import java.awt.*;

public class CalculatorView extends JFrame {

    JTextField display = new JTextField();
    JButton[] numberButtons = new JButton[10];
    JButton addBtn = new JButton("+");
    JButton subBtn = new JButton("-");
    JButton mulBtn = new JButton("*");
    JButton divBtn = new JButton("/");
    JButton eqBtn = new JButton("=");
    JButton clearBtn = new JButton("C");

    public CalculatorView() {
        setTitle("Calculator");
        setSize(300, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        display.setFont(new Font("Arial", Font.BOLD, 24));
        display.setEditable(false);
        add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 4, 5, 5));

        for (int i = 0; i < 10; i++) {
            numberButtons[i] = new JButton(String.valueOf(i));
            panel.add(numberButtons[i]);
        }

        panel.add(addBtn);
        panel.add(subBtn);
        panel.add(mulBtn);
        panel.add(divBtn);
        panel.add(eqBtn);
        panel.add(clearBtn);

        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }
}