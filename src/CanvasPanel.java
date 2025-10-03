import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class CanvasPanel extends JPanel {
    private List<Point> controlPoints;
    private List<List<Point>> animationSteps;
    private int currentStep;
    private boolean isAnimating;
    private Timer animationTimer;
    
    private static final int POINT_RADIUS = 5;
    private static final int MAX_STEPS = 7;
    private static final int ANIMATION_DELAY = 1000; // milliseconds
    
    public CanvasPanel() {
        controlPoints = new ArrayList<>();
        animationSteps = new ArrayList<>();
        currentStep = 0;
        isAnimating = false;
        
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(800, 600));
        
        setupMouseListeners();
        setupAnimationTimer();
    }
    
    private void setupMouseListeners() {
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (e.getButton() == MouseEvent.BUTTON1) { 
                    if (!isAnimating) {
                        controlPoints.add(new Point(e.getX(), e.getY()));
                        resetAnimation();
                        repaint();
                    }
                }
            }
        });
    }
    
    private void setupAnimationTimer() {
        animationTimer = new Timer(ANIMATION_DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (isAnimating) {
                    currentStep++;
                    if (currentStep >= animationSteps.size()) {
                        currentStep = 0;
                    }
                    repaint();
                }
            }
        });
    }
    
    private void resetAnimation() {
        animationSteps = ChaikinAlgorithm.generateAllSteps(controlPoints, MAX_STEPS);
        currentStep = 0;
    }
    
    public void startAnimation() {
        if (controlPoints.size() >= 2 && !isAnimating) {
            isAnimating = true;
            animationTimer.start();
        }
    }
    
    public void stopAnimation() {
        isAnimating = false;
        animationTimer.stop();
    }
    
    public void clearCanvas() {
        controlPoints.clear();
        animationSteps.clear();
        currentStep = 0;
        stopAnimation();
        repaint();
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Draw control points
        g2d.setColor(Color.RED);
        for (Point p : controlPoints) {
            g2d.fillOval((int)p.x - POINT_RADIUS, (int)p.y - POINT_RADIUS, 
                         POINT_RADIUS * 2, POINT_RADIUS * 2);
        }
        
        // Draw current step
        if (!animationSteps.isEmpty() && currentStep < animationSteps.size()) {
            List<Point> currentPoints = animationSteps.get(currentStep);
            
            if (currentPoints.size() == 1) {
                // Single point
                Point p = currentPoints.get(0);
                g2d.setColor(Color.BLUE);
                g2d.fillOval((int)p.x - POINT_RADIUS, (int)p.y - POINT_RADIUS, 
                             POINT_RADIUS * 2, POINT_RADIUS * 2);
            } else if (currentPoints.size() >= 2) {
                // Draw lines between points
                g2d.setColor(Color.BLUE);
                g2d.setStroke(new BasicStroke(2));
                
                for (int i = 0; i < currentPoints.size() - 1; i++) {
                    Point p1 = currentPoints.get(i);
                    Point p2 = currentPoints.get(i + 1);
                    g2d.drawLine((int)p1.x, (int)p1.y, (int)p2.x, (int)p2.y);
                }
                
                // Draw points of current step
                g2d.setColor(Color.BLUE);
                for (Point p : currentPoints) {
                    g2d.fillOval((int)p.x - POINT_RADIUS/2, (int)p.y - POINT_RADIUS/2, 
                                 POINT_RADIUS, POINT_RADIUS);
                }
            }
        }
        
        // Display step information
        g2d.setColor(Color.BLACK);
        if (isAnimating && !animationSteps.isEmpty()) {
            g2d.drawString("Step: " + currentStep + "/" + (animationSteps.size() - 1), 10, 20);
        } else if (controlPoints.size() >= 2) {
            g2d.drawString("Press ENTER to start animation", 10, 20);
        } else if (controlPoints.isEmpty()) {
            g2d.drawString("Click to add control points", 10, 20);
        }
    }
    
    public List<Point> getControlPoints() {
        return controlPoints;
    }
}