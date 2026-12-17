import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.*;

public class Calculator implements ActionListener {

    JFrame jFrame;
    JTextField jTextField;

    JButton[] numButtons = new JButton[10];
    JButton[] funcButtons = new JButton[21];

    JButton addition, sub, multi, div;
    JButton dot, equal, neg, clear;
    JButton pi, root, ex, dec, sqr, ebut, per, right, left, back;
    JButton sin, cos, tan;

    double accumulator = 0.0;
    String selectedOperation = "";

    public Calculator() {
        // Main Frame setup
        jFrame = new JFrame("SmartCalc-1.0");
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jFrame.setSize(450, 520); // Slightly increased height to fit panel padded
        jFrame.setLayout(null);
        jFrame.setResizable(false);
        jFrame.getContentPane().setBackground(new Color(20, 20, 20));

        // Text Field setup
        Font textFieldFont = new Font("Cambria Math", Font.BOLD, 35);
        jTextField = new JTextField();
        jTextField.setBounds(40, 30, 355, 60);
        jTextField.setFont(textFieldFont);
        jTextField.setBackground(new Color(35, 35, 35));
        jTextField.setForeground(Color.white);
        jTextField.setCaretColor(Color.WHITE);
        jTextField.setHorizontalAlignment(SwingConstants.RIGHT);
        jTextField.setEditable(false);

        LineBorder border = new LineBorder(new Color(40, 40, 40), 2);
        jTextField.setBorder(border);
        jTextField.setText("");
        jFrame.add(jTextField);

        // Buttons Font
        Font buttonsFont = new Font("Cambria Math", Font.PLAIN, 16);

        // Instantiate number buttons
        for (int i = 0; i < numButtons.length; i++) {
            JButton newButton = new JButton(String.valueOf(i));
            newButton.setFont(buttonsFont);
            newButton.setFocusable(false);
            newButton.addActionListener(this);
            numButtons[i] = newButton;
            numButtons[i].setBackground(new Color(30, 30, 30));
            numButtons[i].setForeground(Color.WHITE);
            numButtons[i].setBorder(new LineBorder(new Color(30, 30, 30), 2));
            numButtons[i].setFocusPainted(false);
        }

        // Instantiate functional buttons
        addition = new JButton("+");
        sub = new JButton("-");
        multi = new JButton("×");
        div = new JButton("÷");

        dot = new JButton(".");
        equal = new JButton("=");
        neg = new JButton("+/-");
        clear = new JButton("AC");

        pi = new JButton("π");
        root = new JButton("√x");
        ex = new JButton("xˣ");
        dec = new JButton("x10");
        sqr = new JButton("x²");
        ebut = new JButton("e");
        left = new JButton("(");
        right = new JButton(")");
        per = new JButton("%");
        back = new JButton("<-");

        sin = new JButton("sin");
        cos = new JButton("cos");
        tan = new JButton("tan");

        funcButtons[0] = addition;
        funcButtons[1] = sub;
        funcButtons[2] = multi;
        funcButtons[3] = div;
        funcButtons[4] = dot;
        funcButtons[5] = equal;
        funcButtons[6] = neg;
        funcButtons[7] = clear;
        funcButtons[8] = pi;
        funcButtons[9] = root;
        funcButtons[10] = ex;
        funcButtons[11] = dec;
        funcButtons[12] = sin;
        funcButtons[13] = cos;
        funcButtons[14] = tan;
        funcButtons[15] = ebut;
        funcButtons[16] = left;
        funcButtons[17] = right;
        funcButtons[18] = per;
        funcButtons[19] = sqr;
        funcButtons[20] = back;

        for (int i = 0; i < funcButtons.length; i++) {
            funcButtons[i].setFont(buttonsFont);
            funcButtons[i].setFocusable(false);
            funcButtons[i].addActionListener(this);
            funcButtons[i].setBackground(new Color(40, 40, 40));
            funcButtons[i].setForeground(Color.WHITE);
            funcButtons[i].setBorder(new LineBorder(new Color(30, 30, 30), 2));
            funcButtons[i].setFocusPainted(false);
        }

        // Grid Panel Setup (8 rows, 4 columns = 32 slots total)
        JPanel jPanel = new JPanel();
        jPanel.setBounds(40, 105, 355, 350);
        jPanel.setLayout(new GridLayout(8, 4, 5, 5));
        jPanel.setBackground(new Color(20, 20, 20));

        // Row 1
        jPanel.add(sin);
        jPanel.add(cos);
        jPanel.add(tan);
        jPanel.add(clear);

        // Row 2
        jPanel.add(root);
        jPanel.add(pi);
        jPanel.add(ebut);
        jPanel.add(back);

        // Row 3
        jPanel.add(sqr);
        jPanel.add(ex);
        jPanel.add(left);
        jPanel.add(right);

        // Row 4
        jPanel.add(numButtons[7]);
        jPanel.add(numButtons[8]);
        jPanel.add(numButtons[9]);
        jPanel.add(addition);

        // Row 5
        jPanel.add(numButtons[4]);
        jPanel.add(numButtons[5]);
        jPanel.add(numButtons[6]);
        jPanel.add(sub);

        // Row 6
        jPanel.add(numButtons[1]);
        jPanel.add(numButtons[2]);
        jPanel.add(numButtons[3]);
        jPanel.add(multi);

        // Row 7
        jPanel.add(dot);
        jPanel.add(numButtons[0]);
        jPanel.add(per);
        jPanel.add(div);

        // Row 8 (Padded with extra function buttons to fill all 32 grid slots)
        jPanel.add(neg);
        jPanel.add(dec);
        jPanel.add(equal);
        jPanel.add(new JLabel("")); // Dummy component to preserve 8x4 structure

        jFrame.add(jPanel);
        jFrame.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        JButton source = (JButton) e.getSource();

        for (int i = 0; i < numButtons.length; i++) {
            if (source == numButtons[i]) {
                jTextField.setText(jTextField.getText() + source.getText());
            }
        }
        if (source == dot && !jTextField.getText().contains(".")) {
            jTextField.setText(jTextField.getText() + ".");
        }
        if (source == addition && !jTextField.getText().equals("")) {
            accumulator = Double.parseDouble(jTextField.getText());
            selectedOperation = "+";
            jTextField.setText("");
        }
        if (source == sub && !jTextField.getText().equals("")) {
            accumulator = Double.parseDouble(jTextField.getText());
            selectedOperation = "-";
            jTextField.setText("");
        }
        if (source == multi && !jTextField.getText().equals("")) {
            accumulator = Double.parseDouble(jTextField.getText());
            selectedOperation = "x";
            jTextField.setText("");
        }
        if (source == div && !jTextField.getText().equals("")) {
            accumulator = Double.parseDouble(jTextField.getText());
            selectedOperation = "÷";
            jTextField.setText("");
        }
        if (source == neg && !jTextField.getText().equals("")) {
            double newValue = -Double.parseDouble(jTextField.getText());
            jTextField.setText(String.valueOf(newValue));
        }
        if (source == clear) {
            jTextField.setText("");
            accumulator = 0.0;
            selectedOperation = "";
        }
        if (source == pi) {
            jTextField.setText(jTextField.getText() + Math.PI);
        }
        if (source == ebut) {
            jTextField.setText(jTextField.getText() + Math.E);
        }
        if (source == ex && !jTextField.getText().equals("")) {
            accumulator = Double.parseDouble(jTextField.getText());
            selectedOperation = "xˣ";
            jTextField.setText("");
        }
        if (source == root && !jTextField.getText().equals("")) {
            double value = Double.parseDouble(jTextField.getText());
            jTextField.setText(String.valueOf(Math.sqrt(value)));
        }
        if (source == sqr && !jTextField.getText().equals("")) {
            double value = Double.parseDouble(jTextField.getText());
            jTextField.setText(String.valueOf(value * value));
        }
        if (source == dec && !jTextField.getText().equals("")) {
            double value = Double.parseDouble(jTextField.getText());
            jTextField.setText(String.valueOf(value * 10));
        }
        if (source == sin && !jTextField.getText().equals("")) {
            double value = Double.parseDouble(jTextField.getText());
            jTextField.setText(String.valueOf(Math.sin(Math.toRadians(value))));
        }
        if (source == cos && !jTextField.getText().equals("")) {
            double value = Double.parseDouble(jTextField.getText());
            jTextField.setText(String.valueOf(Math.cos(Math.toRadians(value))));
        }
        if (source == tan && !jTextField.getText().equals("")) {
            double value = Double.parseDouble(jTextField.getText());
            jTextField.setText(String.valueOf(Math.tan(Math.toRadians(value))));
        }
        if (source == back) {
            String text = jTextField.getText();
            if (text.length() > 0) {
                jTextField.setText(text.substring(0, text.length() - 1));
            }
        }
        if (source == per && !jTextField.getText().equals("")) {
            double value = Double.parseDouble(jTextField.getText());
            jTextField.setText(String.valueOf(value / 100));
        }
        if (source == equal && !selectedOperation.equals("") && !jTextField.getText().equals("")) {
            double textFieldValue = Double.parseDouble(jTextField.getText());
            double newValue = 0.0;
            switch (selectedOperation) {
                case "+":
                    newValue = accumulator + textFieldValue;
                    break;
                case "-":
                    newValue = accumulator - textFieldValue;
                    break;
                case "x":
                    newValue = accumulator * textFieldValue;
                    break;
                case "÷":
                    newValue = accumulator / textFieldValue;
                    break;
                case "xˣ":
                    newValue = Math.pow(accumulator, textFieldValue);
                    break;
            }
            accumulator = 0.0;
            selectedOperation = "";
            jTextField.setText(String.valueOf(newValue));
        }
    }
}