package semestr1.practise12;

import java.util.*;

public class SetMathUtils {
    public static <T> Set<T> union(Set<T> a, Set<T> b){
    Set<T> u = new HashSet<>(a);
        u.addAll(b);
    return u;
    }
    public static <T> Set<T> intersection(Set<T> a, Set<T> b){
    Set<T> i = new HashSet<>(a);
    i.retainAll(b);
    return i;
    }
    public static <T> Set<T> difference(Set<T> a, Set<T> b){
    Set<T> d = new HashSet<>(a);
    d.removeAll(b);
    return d;
    }
    public static <T> Set<T> symmetricDifference(Set<T> a, Set<T> b){
        return difference(union(a, b), intersection(a, b));
    }
}
