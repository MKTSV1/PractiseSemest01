package semestr1.practise12.Task1UniquePointsAndSets;

import java.util.ArrayList;
import java.util.HashSet;

public class Task1UniquePointsAndSets {
    public static void main(String[] args) {
        ArrayList<Point2D> A = new ArrayList<>();
        Point2D firts = new Point2D(0,0);
        Point2D second = new Point2D(3,4);
        Point2D third = new Point2D(1,2);
        Point2D fourth = new Point2D(3,4);
        Point2D fifth = new Point2D(6,8);
        Point2D sixth = new Point2D(5,0);
        Point2D seventh = new Point2D(1,2);
        A.add(firts);
        A.add(second);
        A.add(third);
        A.add(fourth);
        A.add(fifth);
        A.add(sixth);
        A.add(seventh);
        ArrayList<Point2D> B = new ArrayList<>();
        B.add(second);
        B.add(sixth);
        Point2D eighth = new Point2D(2,2);
        B.add(eighth);
        Point2D ninth = new Point2D(8,6);
        B.add(ninth);
        B.add(eighth);
        Point2D tenth = new Point2D(0,10);
        B.add(tenth);
        HashSet<Point2D> setA = new HashSet<>(A);
        HashSet<Point2D> setB = new HashSet<>(B);
        HashSet<Point2D> setUnion = PointSetUtils.union(setA, setB);
        HashSet<Point2D> setIntersection = PointSetUtils.intersection(setA, setB);
        HashSet<Point2D> setDifference = PointSetUtils.difference(setA, setB);
        System.out.println("==================== ГЕОДЕЗИЧНИЙ РАДАР: HASHSET TA ITERATOR ===================");
        System.out.println("Сенсор А: отримано " + A.size() + " точок -> унікальних (HashSet): " + setA.size() + " " + setA);
        System.out.println("Сенсор B: отримано " + B.size() + " точок -> унікальних (HashSet): " + setB.size() + " " + setB);
        System.out.println("\n---Операції над множинами (HashSet) ---");
        System.out.println("Об'єднання (A U B) [" + setUnion.size() + "]: " + setUnion);
        System.out.println("Перетин (A ∩ B) [" + setIntersection.size() + "]: " + setIntersection);
        System.out.println("Різниця (A \\ B) [" + setDifference.size() + "]: " + setDifference);
        System.out.println("\n---Фільтрація через Iterator (R_max = 7.0) ---");
        int deletePoints = PointSetUtils.removeFarPoints(setUnion,7.0);
        System.out.println("Видалено точок поза радіусом: " + deletePoints);
        System.out.println("Залишилось у зоні [" + setUnion.size() + "]: " + setUnion);
        System.out.println("===================================================================================");
    }
}
