import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.time.LocalDateTime;
import java.util.Random;

public class SimpleMenuApp extends JFrame {
    private JTextArea textArea = new JTextArea();
    private Color greenColor = new Color(new Random().nextInt(100), 150 + new Random().nextInt(106), new Random().nextInt(150));
    
    public SimpleMenuApp() {
        setTitle("Menu App");
        setSize(500, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        // Create menu
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Menu");
        
        // Menu item 1: Date/Time
        JMenuItem item1 = new JMenuItem("Show Date/Time");
        item1.addActionListener(e -> textArea.append("Date/Time: " + LocalDateTime.now() + "\n"));
        
        // Menu item 2: Save to file
        JMenuItem item2 = new JMenuItem("Save to File");
        item2.addActionListener(e -> {
            try {
                new FileWriter("log.txt").append(textArea.getText()).close();
                textArea.append("Saved to log.txt\n");
            } catch (IOException ex) {
                textArea.append("Save error\n");
            }
        });
        
        // Menu item 3: Change background
        JMenuItem item3 = new JMenuItem("Green Background");
        item3.addActionListener(e -> {
            setContentPane(new JPanel() {{ setBackground(greenColor); add(new JScrollPane(textArea)); }});
            revalidate();
            textArea.append("Background changed to RGB(" + greenColor.getRed() + "," + 
                          greenColor.getGreen() + "," + greenColor.getBlue() + ")\n");
        });
        
        // Menu item 4: Exit
        JMenuItem item4 = new JMenuItem("Exit");
        item4.addActionListener(e -> System.exit(0));
        
        menu.add(item1);
        menu.add(item2);
        menu.add(item3);
        menu.add(item4);
        menuBar.add(menu);
        setJMenuBar(menuBar);
        
        add(new JScrollPane(textArea));
        setVisible(true);
    }
    
    public static void main(String[] args) {
        new SimpleMenuApp();
    }
}