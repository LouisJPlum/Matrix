import javax.swing.JFrame;
import javax.swing.JLabel;

public class Main {

    public static void window() {
        JFrame frame = new JFrame("Window");
        frame.setSize(500, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        JLabel label = new JLabel("Hello World");
        label.setHorizontalAlignment(JLabel.CENTER);
        frame.add(label);
        frame.setVisible(true);
    }
    public static void main(String[] args) {
        window();
    }
}