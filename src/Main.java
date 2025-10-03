import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            createAndShowGUI();
        });
    }
    
    private static void createAndShowGUI() {
        JFrame frame = new JFrame("Chaikin's");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        CanvasPanel canvasPanel = new CanvasPanel();
        frame.add(canvasPanel, BorderLayout.CENTER);
        

        setupKeyBindings(frame, canvasPanel);
        
        
        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new FlowLayout());
        
        JLabel instructions = new JLabel(
            "<html><div style='text-align: center;'>" +
            "Left Click: Add control points<br>" +
            "ENTER: Start/Stop animation<br>" +
            "C: Clear canvas<br>" +
            "ESC: Exit" +
            "</div></html>"
        );
        controlPanel.add(instructions);
        
        frame.add(controlPanel, BorderLayout.SOUTH);
        
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
    
    private static void setupKeyBindings(JFrame frame, CanvasPanel canvasPanel) {
        InputMap inputMap = canvasPanel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = canvasPanel.getActionMap();
        
        // ENTER
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0), "startAnimation");
        actionMap.put("startAnimation", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (canvasPanel.getControlPoints().size() >= 2) {
                    canvasPanel.startAnimation();
                }
            }
        });
        
        // C key 
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_C, 0), "clearCanvas");
        actionMap.put("clearCanvas", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                canvasPanel.clearCanvas();
            }
        });
        
        // ESC key
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "exit");
        actionMap.put("exit", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
    }
}