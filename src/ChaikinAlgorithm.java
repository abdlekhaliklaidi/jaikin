import java.util.ArrayList;
import java.util.List;

public class ChaikinAlgorithm {
    
    public static List<Point> chaikinStep(List<Point> controlPoints) {
        List<Point> newPoints = new ArrayList<>();
        
        if (controlPoints.size() < 2) {
            return new ArrayList<>(controlPoints);
        }
        
        for (int i = 0; i < controlPoints.size() - 1; i++) {
            Point p0 = controlPoints.get(i);
            Point p1 = controlPoints.get(i + 1);
            
            // Calculate the two new points (25% and 75% along the line)
            Point q = new Point(
                0.75 * p0.x + 0.25 * p1.x,
                0.75 * p0.y + 0.25 * p1.y
            );
            
            Point r = new Point(
                0.25 * p0.x + 0.75 * p1.x,
                0.25 * p0.y + 0.75 * p1.y
            );
            
            newPoints.add(q);
            newPoints.add(r);
        }
        
        return newPoints;
    }
    
    public static List<List<Point>> generateAllSteps(List<Point> controlPoints, int maxSteps) {
        List<List<Point>> allSteps = new ArrayList<>();
        
        if (controlPoints.size() < 2) {
            allSteps.add(controlPoints);
            return allSteps;
        }
        
        List<Point> currentPoints = new ArrayList<>(controlPoints);
        allSteps.add(new ArrayList<>(currentPoints));
        
        for (int step = 0; step < maxSteps; step++) {
            currentPoints = chaikinStep(currentPoints);
            allSteps.add(new ArrayList<>(currentPoints));
        }
        
        return allSteps;
    }
}