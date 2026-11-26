package semestr1.practise12.Task1UniquePointsAndSets;

import java.util.HashSet;
import java.util.Iterator;

public class PointSetUtils {
    public static HashSet<Point2D> union(HashSet<Point2D> a, HashSet<Point2D> b){
        HashSet<Point2D> temp = new HashSet<>(a);
        temp.addAll(b);
        return temp;
    }
    public static HashSet<Point2D> intersection(HashSet<Point2D> a, HashSet<Point2D> b){
        HashSet<Point2D> temp = new HashSet<>(a);
        temp.retainAll(b);
        return temp;
    }
    public static HashSet<Point2D> difference(HashSet<Point2D> a, HashSet<Point2D> b){
        HashSet<Point2D> temp = new HashSet<>(a);
        temp.removeAll(b);
        return temp;
    }
    public static int removeFarPoints(HashSet<Point2D> a, double maxRadius){
        int count = 0;
        Iterator<Point2D> it = a.iterator();
        while(it.hasNext()){
            Point2D p = it.next();
        if (p.distanceFromOrigin() > maxRadius){
            it.remove();
            count++;
        }
        }
        return count;
    }
}
