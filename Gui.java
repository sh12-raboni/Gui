import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;

public class LabReport04 extends JFrame {

    private DrawPanel panel;

    public LabReport04() {
        setTitle("Circle Drawer");
        setSize(600, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        panel = new DrawPanel();
        add(panel, BorderLayout.CENTER);

        JButton draw = new JButton("Draw Circle");
        JButton clear = new JButton("Clear");

        JPanel p = new JPanel();
        p.add(draw);
        p.add(clear);
        add(p, BorderLayout.SOUTH);

        draw.addActionListener(e -> panel.addCircle());
        clear.addActionListener(e -> panel.clearAll());
    }

    class DrawPanel extends JPanel {
        private final List<Point> list = new ArrayList<>();
        private final Random r = new Random();
        private final int D = 40;

        void addCircle() {
            if (getWidth() < D || getHeight() < D) return;
            list.add(new Point(
                    r.nextInt(getWidth() - D),
                    r.nextInt(getHeight() - D)
            ));
            repaint();
        }

        void clearAll() {
            list.clear();
            repaint();
             }

        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.setColor(Color.BLUE);
            for (Point p : list)
                g.fillOval(p.x, p.y, D, D);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LabReport04().setVisible(true));
    }
}