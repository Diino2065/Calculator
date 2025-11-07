import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calculator extends JFrame {
    public JPanel CalculatorPanel;

    private JButton ACButton;
    private JButton CommaButton;
    private JButton SumButton;
    private JButton SubtractionButton;
    private JButton MultiplicationButton;
    private JButton DivisionButton;
    private JButton PercentButton;
    private JButton AbsButton;
    private JButton modButton;
    private JButton EqualsButton;

    private JButton ZeroButton;
    private JButton OneButton;
    private JButton TwoButton;
    private JButton ThreeButton;
    private JButton FourButton;
    private JButton FiveButton;
    private JButton SixButton;
    private JButton SevenButton;
    private JButton EightButton;
    private JButton NineButton;


    //dugmad unarni
    //DUGMAD
    private JButton SqrtButton;
    private JButton SquareButton;
    private JButton SignChangeButton;

    private JTextField ResultTextField;

    private double firstNumber = 0;
    private double secondNumber = 0;
    private String operator = "";
    private boolean isNewOperation = true;

    public Calculator() {

        setLocationRelativeTo(null);
        CalculatorPanel = new JPanel();
        CalculatorPanel.setLayout(new BorderLayout(5, 5));

        ResultTextField = new JTextField("0");
        ResultTextField.setHorizontalAlignment(SwingConstants.RIGHT);
        ResultTextField.setEditable(false);
        ResultTextField.setFont(new Font("Arial", Font.BOLD, 24));
        CalculatorPanel.add(ResultTextField, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(5, 4, 5, 5));



        ACButton = new JButton("AC");
        CommaButton = new JButton(".");
        SumButton = new JButton("+");
        SubtractionButton = new JButton("-");
        MultiplicationButton = new JButton("*");
        DivisionButton = new JButton("/");
        PercentButton = new JButton("%");
        AbsButton = new JButton("ABS");
        modButton = new JButton("MOD");
        EqualsButton = new JButton("=");


        //unarni
        SqrtButton = new JButton("√");
        SquareButton = new JButton("x²");
        SignChangeButton = new JButton("±");


        ZeroButton = new JButton("0");
        OneButton = new JButton("1");
        TwoButton = new JButton("2");
        ThreeButton = new JButton("3");
        FourButton = new JButton("4");
        FiveButton = new JButton("5");
        SixButton = new JButton("6");
        SevenButton = new JButton("7");
        EightButton = new JButton("8");
        NineButton = new JButton("9");







        buttonPanel.add(SevenButton);
        buttonPanel.add(EightButton);
        buttonPanel.add(NineButton);
        buttonPanel.add(DivisionButton);

        buttonPanel.add(FourButton);
        buttonPanel.add(FiveButton);
        buttonPanel.add(SixButton);
        buttonPanel.add(MultiplicationButton);

        buttonPanel.add(OneButton);
        buttonPanel.add(TwoButton);
        buttonPanel.add(ThreeButton);
        buttonPanel.add(SubtractionButton);

        buttonPanel.add(ZeroButton);
        buttonPanel.add(CommaButton);
        buttonPanel.add(EqualsButton);
        buttonPanel.add(SumButton);

        buttonPanel.add(ACButton);
        buttonPanel.add(PercentButton);
        buttonPanel.add(AbsButton);
        buttonPanel.add(modButton);

        //panel add
        buttonPanel.add(SqrtButton);
        buttonPanel.add(SquareButton);
        buttonPanel.add(SignChangeButton);

        CalculatorPanel.add(buttonPanel, BorderLayout.CENTER);


        ActionListener numberListener = new NumberListener();
        ZeroButton.addActionListener(numberListener);
        OneButton.addActionListener(numberListener);
        TwoButton.addActionListener(numberListener);
        ThreeButton.addActionListener(numberListener);
        FourButton.addActionListener(numberListener);
        FiveButton.addActionListener(numberListener);
        SixButton.addActionListener(numberListener);
        SevenButton.addActionListener(numberListener);
        EightButton.addActionListener(numberListener);
        NineButton.addActionListener(numberListener);

        CommaButton.addActionListener(e -> addDecimalPoint());

        SumButton.addActionListener(e -> setOperator("+"));
        SubtractionButton.addActionListener(e -> setOperator("-"));
        MultiplicationButton.addActionListener(e -> setOperator("*"));
        DivisionButton.addActionListener(e -> setOperator("/"));
        modButton.addActionListener(e -> setOperator("%"));
        //ac listeneri za unarne

        SqrtButton.addActionListener(e -> applySqrt());
        SquareButton.addActionListener(e -> applySquare());
        SignChangeButton.addActionListener(e -> changeSign());



        PercentButton.addActionListener(e -> applyPercent());
        AbsButton.addActionListener(e -> applyAbs());

        EqualsButton.addActionListener(e -> calculateResult());
        ACButton.addActionListener(e -> clear());
    }




    private class NumberListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String value = ((JButton) e.getSource()).getText();
            if (isNewOperation) {
                ResultTextField.setText(value);
                isNewOperation = false;
            } else {
                ResultTextField.setText(ResultTextField.getText() + value);
            }
        }
    }


    private void setOperator(String op) {
        if (!operator.isEmpty()) {
            calculateResult();
        }
        firstNumber = Double.parseDouble(ResultTextField.getText());
        operator = op;
        isNewOperation = true;
    }



    private void addDecimalPoint() {
        if (!ResultTextField.getText().contains(".")) {
            ResultTextField.setText(ResultTextField.getText() + ".");
            isNewOperation = false;
        }
    }

    private void calculateResult() {
        secondNumber = Double.parseDouble(ResultTextField.getText());
        double result = switch (operator) {
            case "+" -> firstNumber + secondNumber;
            case "-" -> firstNumber - secondNumber;
            case "*" -> firstNumber * secondNumber;
            case "/" -> secondNumber != 0 ? firstNumber / secondNumber : 0;
            case "%" -> firstNumber % secondNumber;
            default -> Double.parseDouble(ResultTextField.getText());
        };
        ResultTextField.setText(String.valueOf(result));
        firstNumber = result;
        operator = "";
        isNewOperation = true;
    }

    private void applyAbs() {
        double value = Double.parseDouble(ResultTextField.getText());
        ResultTextField.setText(String.valueOf(Math.abs(value)));
    }

    private void applyPercent() {
        double value = Double.parseDouble(ResultTextField.getText());
        ResultTextField.setText(String.valueOf(value / 100));
        isNewOperation = true;
    }

    private void clear() {
        ResultTextField.setText("0");
        firstNumber = 0;
        secondNumber = 0;
        operator = "";
        isNewOperation = true;
    }



    private void applySqrt() {
        double value = Double.parseDouble(ResultTextField.getText());
        if (value >= 0) {
            ResultTextField.setText(String.valueOf(Math.sqrt(value)));
            isNewOperation = true;
        } else {
            ResultTextField.setText("Error");
        }
    }

    private void applySquare() {
        double value = Double.parseDouble(ResultTextField.getText());
        ResultTextField.setText(String.valueOf(value * value));
        isNewOperation = true;
    }

    private void changeSign() {
        double value = Double.parseDouble(ResultTextField.getText());
        ResultTextField.setText(String.valueOf(-value));
    }





}
