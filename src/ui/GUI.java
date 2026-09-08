package ui;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.SwingConstants;
import java.awt.Font;


public class GUI {

    private JFrame menu;

    public GUI() {
        menu = new JFrame("2D3DMaze");
        menu.setSize(1000,1000);
        menu.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        menu.setLocationRelativeTo(null);
        menu.setVisible(true);
        JLabel label = new JLabel("2D3D Maze", SwingConstants.CENTER);
        // 2. Change font and size so it's easy to see
        label.setFont(new Font("Arial", Font.BOLD, 70));

        // 3. Add the label to the frame
        menu.add(label);
        menu.setLayout(null); // Turn off automatic layout positioning
        label.setBounds(300, 200, 400, 70); // (x position, y position, width, height)
    }

}
