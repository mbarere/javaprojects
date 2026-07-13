
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
public class RadioButtonUtils {
    private RadioButtonUtils() {
        // Private constructor so you can't create instances
    }
    public static Container createRadioButtonGrouping (String elements[],
                                                       String title) {
        JPanel panel = new JPanel(new GridLayout(0, 1));
// If title set, create titled border
        if (title != null) {
            Border border = BorderFactory.createTitledBorder(title);
            panel.setBorder(border);
        }
        // Create group
        ButtonGroup group = new ButtonGroup();
        JRadioButton aRadioButton;
// For each String passed in:
// Create button, add to panel, and add to group
        for (int i=0, n=elements.length; i<n; i++) {
            aRadioButton = new JRadioButton(elements[i]);
            panel.add(aRadioButton);
            group.add(aRadioButton);
        }
        return panel;
    }
}

