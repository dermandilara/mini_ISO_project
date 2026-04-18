import javax.swing.*;
import java.awt.*;

public class Main{
    static CardLayout layout = new CardLayout();
    static JPanel mainPanel = new JPanel(layout);

    public static void main(String[] args){
        JFrame frame = new JFrame("Mini ISO App");
        frame.setSize(400,200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new BoxLayout(inputPanel, BoxLayout.Y_AXIS));
        JTextField value1 = new JTextField(5);
        JTextField value2 = new JTextField(5);

        inputPanel.add(new JLabel("User Satisfaction(0-100):"));
        inputPanel.add(value1);
        inputPanel.add(new JLabel("Response Time(0-60):"));
        inputPanel.add(value2);

        JButton calculate = new JButton("Calculate");

        JPanel resultPanel = new JPanel();
        JLabel resultLabel = new JLabel("Result will appear here");

        resultPanel.add(resultLabel);

        JButton back = new JButton("Back");
        resultPanel.add(back);


        calculate.addActionListener(e ->{
            try{
                double v1 = Double.parseDouble(value1.getText());
                double v2 = Double.parseDouble(value2.getText());

                metricClass m1 = new metricClass("Satisfaction",0,100,v1);
                metricClass m2 = new metricClass("Time",0,60,v2);

                double s1 = m1.calculateScore(true);
                double s2 = m2.calculateScore(false);

                double avg = (s1 + s2) / 2;

                resultLabel.setText("Score: " + avg);

                layout.show(mainPanel, "result");
            } catch(Exception ex){
                JOptionPane.showMessageDialog(frame,"Enter numbers please.");
            }
        });

        back.addActionListener(e -> layout.show(mainPanel,"input"));

        inputPanel.add(calculate);

        mainPanel.add(inputPanel,"input");
        mainPanel.add(resultPanel,"result");

        frame.add(mainPanel);
        frame.setVisible(true);
    }
}