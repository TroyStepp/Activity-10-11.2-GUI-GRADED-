import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.NumberFormat;

public class ElevenPointTwo{
    public static void main(String[] args) {

        JFrame frame = new JFrame("Distance Converter");
        frame.setSize(400, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(3, 2, 10, 10));

        NumberFormat format = NumberFormat.getNumberInstance();
        format.setMaximumFractionDigits(2);

        JLabel milesLabel = new JLabel("Distance (Miles):");
        JFormattedTextField milesField = new JFormattedTextField(format);
        milesField.setValue(0);

        JButton convertButton = new JButton("Convert");
        JLabel resultLabel = new JLabel("Results: ");

        frame.add(milesLabel);
        frame.add(milesField);
        frame.add(convertButton);
        frame.add(resultLabel);

        convertButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double miles = ((Number) milesField.getValue()).doubleValue();

                    double km = miles * 1.60934;
                    double meters = miles * 1609.34;
                    double feet = miles * 5280;

                    resultLabel.setText("<html>KM: " + String.format("%.2f", km)
                            + "<br>M: " + String.format("%.2f", meters)
                            + "<br>FT: " + String.format("%.2f", feet) + "</html>");

                } catch (Exception ex) {
                    resultLabel.setText("Enter a valid number!");
                }
            }
        });

        frame.setVisible(true);
    }
}