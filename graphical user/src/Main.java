
import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {

        // Define your radio button options
        String[] colors = {"Red", "Green", "Blue"};

        // Use the utility class to create the panel
        Container panel = RadioButtonUtils.createRadioButtonGrouping(colors, "Pick a Color");

        // Create a window (JFrame) to display it
        JFrame frame = new JFrame("Radio Button Demo");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(panel);
        frame.pack();
        frame.setVisible(true);
    }
}