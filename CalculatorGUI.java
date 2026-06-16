import javax.swing.*;
import java.awt.event.*;

public class CalculatorGUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Scientific Calculator");

        JTextField display = new JTextField();
        display.setBounds(20,20,300,40);

        String[] buttons = {
                "7","8","9","/",
                "4","5","6","*",
                "1","2","3","-",
                "0","C","=","+",
                "sin","cos","tan","sqrt"
        };

        JButton[] b = new JButton[buttons.length];

        int x = 20;
        int y = 80;

        for(int i=0;i<buttons.length;i++){

            b[i] = new JButton(buttons[i]);
            b[i].setBounds(x,y,70,40);
            frame.add(b[i]);

            x += 75;

            if((i+1)%4==0){
                x=20;
                y+=50;
            }
        }

        frame.add(display);


        // Numbers
        for(int i=0;i<=9;i++){

            int n=i;

            b[i].addActionListener(e ->
                    display.setText(display.getText()+n));
        }


        // Clear
        b[13].addActionListener(e ->
                display.setText("")
        );


        // Operators
        b[3].addActionListener(e ->
                display.setText(display.getText()+"/"));

        b[7].addActionListener(e ->
                display.setText(display.getText()+"*"));

        b[11].addActionListener(e ->
                display.setText(display.getText()+"-"));

        b[15].addActionListener(e ->
                display.setText(display.getText()+"+"));


        // Equal
        b[14].addActionListener(e -> {

            try {

                String exp = display.getText();
                double result = 0;


                if(exp.contains("+")){

                    String[] n = exp.split("\\+");

                    result =
                    Double.parseDouble(n[0])
                    +
                    Double.parseDouble(n[1]);

                }

                else if(exp.contains("-")){

                    String[] n = exp.split("-");

                    result =
                    Double.parseDouble(n[0])
                    -
                    Double.parseDouble(n[1]);

                }

                else if(exp.contains("*")){

                    String[] n = exp.split("\\*");

                    result =
                    Double.parseDouble(n[0])
                    *
                    Double.parseDouble(n[1]);

                }

                else if(exp.contains("/")){

                    String[] n = exp.split("/");

                    result =
                    Double.parseDouble(n[0])
                    /
                    Double.parseDouble(n[1]);

                }

                display.setText(""+result);

            }
            catch(Exception ex){

                display.setText("Error");

            }

        });


        // Scientific buttons

        b[16].addActionListener(e -> {

            double v =
            Math.sin(Double.parseDouble(display.getText()));

            display.setText(""+v);

        });


        b[17].addActionListener(e -> {

            double v =
            Math.cos(Double.parseDouble(display.getText()));

            display.setText(""+v);

        });


        b[18].addActionListener(e -> {

            double v =
            Math.tan(Double.parseDouble(display.getText()));

            display.setText(""+v);

        });


        b[19].addActionListener(e -> {

            double v =
            Math.sqrt(Double.parseDouble(display.getText()));

            display.setText(""+v);

        });


        frame.setSize(360,400);
        frame.setLayout(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}