package graphingcalculator;

import javax.swing.*;
import java.awt.*;

public class CalculatorWindow extends JFrame {

    private MyCanvas canvas;
    private String functionText;
    private CalculateFunction userFunction;
    private Function fullFunction = null;

    public String getFunctionText() {
        return functionText;
    }

    public CalculatorWindow() {

        // Creates logic object
        userFunction = new CalculateFunction();

        // Sets the JFrame 
        setTitle("Graphing Calculator");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout()); // ensure default layout

        // Creates canvas
        canvas = new MyCanvas();

        // Creates input field and a new button
        JTextField inputField = new JTextField(20);
        JTextField inputIntegralLimits = new JTextField(20);
        JButton drawFunctionButton = new JButton("Plot Function");

        // Listens for if the button was clicked
        drawFunctionButton.addActionListener(e -> {
            functionText = inputField.getText();
            fullFunction = userFunction.getFunc(functionText);
            canvas.repaint();
        });

        // Panel for user function input and for button
        JPanel bottomPanel = new JPanel(new BorderLayout());
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(drawFunctionButton);
        
        bottomPanel.add(inputField, BorderLayout.NORTH);
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Adds all the components on the JFrame
        add(canvas, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        // Finally makes all UI visible
        setVisible(true);
    }
    

    class MyCanvas extends Canvas {
    	
    	int width = 500;
    	int height = 500;

    	double xMin = -10;
    	double xMax = 10;
    	double yMin = -10;
    	double yMax = 10;
        @Override
        public void paint(Graphics g) {
            super.paint(g); // ensures proper painting

            // Origin at (250,250)
            int originX = 250;
            int originY = 250;

            // Draw axes
            g.setColor(Color.BLACK);
            g.drawLine(0, originY, width, originY); // X-axis
            g.drawLine(originX, 0, originX, height); // Y-axis

            // Draw ticks for reference
            g.setColor(Color.GRAY);
            double scaleX = 25; // pixels per x unit
            double scaleY = 25; // pixels per y unit
            for (int i = -10; i <= 10; i++) {
                int xTick = originX + (int)(i * scaleX);
                g.drawLine(xTick, originY - 5, xTick, originY + 5); // x ticks

                int yTick = originY - (int)(i * scaleY);
                g.drawLine(originX - 5, yTick, originX + 5, yTick); // y ticks
            }

            g.setColor(Color.RED);
            int prevX = 0;
            int prevY = 0;
            boolean firstPoint = true;
            
            boolean checkIfNull = false;
            

            if (fullFunction != null) {
	            for (double x = xMin; x <= xMax; x += 0.01) {
	            	
	                Double y = fullFunction.inputVariable(x);
	               
	                
	                if (y == null) {
	                	checkIfNull = true;
	                } else if (y > 10 || y < -10) {
	                	checkIfNull = true;
	                }
	                
	                else {
	                	int xPixel = originX + (int)(x * scaleX);
		                int yPixel = originY - (int)(y * scaleY);
	                	
	                	if (checkIfNull == true) {
	                		checkIfNull = false;
	                		prevX = xPixel;
	                		prevY = yPixel;
	                	}
	                
		
		                if (!firstPoint) {
		                    g.drawLine(prevX, prevY, xPixel, yPixel);
		                } else {
		                    firstPoint = false;
		                }
		
		                prevX = xPixel;
		                prevY = yPixel;
	                }
	                
	            }
            }
        }
    }

    public static void main(String[] args) {
        new CalculatorWindow();
    }
}
