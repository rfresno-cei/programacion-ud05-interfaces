import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        JFrame ventana = new JFrame("Calculadora");
        ventana.setSize(250, 350);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLayout(null);

        JLabel n1 = new JLabel("Número 1");
        n1.setBounds(20, 20, 80, 25);
        ventana.add(n1);

        JLabel n2 = new JLabel("Número 2");
        n2.setBounds(20, 60, 80, 25);
        ventana.add(n2);

        JSpinner input1 = new JSpinner(new SpinnerNumberModel(0, null, null, 1));
        input1.setBounds(100, 20, 100, 25);
        ventana.add(input1);

        JSpinner input2 = new JSpinner(new SpinnerNumberModel(0, null, null, 1));
        input2.setBounds(100, 60, 100, 25);
        ventana.add(input2);

        JButton suma = new JButton("+");
        suma.setBounds(50, 120, 50, 50);
        ventana.add(suma);

        JButton resta = new JButton("-");
        resta.setBounds(110, 120, 50, 50);
        ventana.add(resta);

        JButton multiplicacion = new JButton("*");
        multiplicacion.setBounds(50, 180, 50, 50);
        ventana.add(multiplicacion);

        JButton division = new JButton("/");
        division.setBounds(110, 180, 50, 50);
        ventana.add(division);

        ventana.setVisible(true);

        suma.addActionListener(e -> {
            int num1 = (int) input1.getValue();
            int num2 = (int) input2.getValue();
            int num3 = num1 + num2;
            JOptionPane.showMessageDialog(null, num3, "Suma", JOptionPane.INFORMATION_MESSAGE);
        });

        resta.addActionListener(e -> {
            int num1 = (int) input1.getValue();
            int num2 = (int) input2.getValue();
            int num3 = num1 - num2;
            JOptionPane.showMessageDialog(null, num3, "Resta", JOptionPane.INFORMATION_MESSAGE);
        });

        multiplicacion.addActionListener(e -> {
            int num1 = (int) input1.getValue();
            int num2 = (int) input2.getValue();
            JOptionPane.showMessageDialog(null, (num1 * num2), "Multiplicación", JOptionPane.INFORMATION_MESSAGE);
        });

        division.addActionListener(e -> {
            int num1 = (int) input1.getValue();
            int num2 = (int) input2.getValue();
            if (num2 == 0) {
                JOptionPane.showMessageDialog(null, "No se puede dividir entre 0", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                double num3 = (double) num1 / num2;
                JOptionPane.showMessageDialog(null, num3, "División", JOptionPane.INFORMATION_MESSAGE);
            }
        });
    }
}