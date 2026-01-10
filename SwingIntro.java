// Libraries needed for this file:
import java.awt.Color;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
// Importing * (all) can also be used but is redundant and will take up uneeded file space

public class SwingIntro {

    public static void main(String[] args) {

        JPanel greenPanel = new JPanel(); // Creates a panel var that can be used to contain elements
        greenPanel.setBackground(Color.green); // Panel color is set to a default green

        // Create a var for the image
        ImageIcon image = new ImageIcon("not-a-pic.jpg"); // Seems repetitive but you'll eventually understand the reasoning

        // Create a var for the label and set its text
        JLabel label = new JLabel(); // Creates a label var to be used for text or images or etc.
        label.setText("Truth: this is an image."); // Gives the label text to show
        label.setIcon(image); // Gives the label an image to put on screen

        // Center text relative to icon
        label.setHorizontalTextPosition(JLabel.CENTER); // Text is put center on the x-axis
        label.setVerticalTextPosition(JLabel.BOTTOM); // Texts gets placed on the bottom of the window

        // Center label in frame
        label.setHorizontalAlignment(JLabel.CENTER); // Centers the label on the x-axis
        label.setVerticalAlignment(JLabel.CENTER); // Centers the label on the y-axis

        // Create frame
        JFrame frame = new JFrame(); // Creates a var for the frame
        frame.setTitle("My Swing Project"); // Names the window
        frame.setIconImage(image.getImage()); // Puts the wanted image var on the screen
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Clicking the X closes the window
        frame.setResizable(false); // Stretching the window is disabled

        frame.add(label); // Adding the label to the screen
        frame.pack(); // Sizes frame to fit contents
        frame.setLocationRelativeTo(null); // Center the label on screen
        frame.setVisible(true); // Makes the frame visible

        frame.add(greenPanel); // Remember to add onto the frame
    }
}
