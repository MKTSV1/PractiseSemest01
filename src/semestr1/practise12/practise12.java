package semestr1.practise12;

import java.util.*;

public class practise12 {
    public static boolean registerPromoCode(Set<String> activeCodes, String code){
        if (code == null || code.trim().isEmpty()) {
            System.out.println("Промокод порожній, або його вже не існує");
            return false;
        }
        activeCodes.add(code);
        System.out.println("Успішно! Знижка 20%");
        return true;
    }
    public static <T> double jaccardSimilarity(Set<T> a, Set<T> b){
        if (a.isEmpty()  && b.isEmpty()){
            return 1.0;
        }
        HashSet<T> A = new HashSet<>(a);
        HashSet<T> B = new HashSet<>(b);
        A.retainAll(B);
        int numerator = A.size();
        B.addAll(a);
        int denumerator = B.size();
        return (double) numerator / denumerator;
    }
    boolean hasAccess(Set<String> userPerms, Set<String> requiredPerms){
return true;
    }
    public static void main(String[] args) {
        //Завдання 1
        Set<String> langs = new HashSet<>();
        langs.add("Java");
        langs.add("Python");
        langs.add("C++");
        langs.add("Kotlin");
        langs.add("Python");
        System.out.println(langs);
        System.out.println(langs.size() + " | " + langs.contains("Java") + " | " + langs.contains("Rust"));
        langs.remove("C++");
        System.out.println(langs);
        //Завдання 2
        String[] cities = {"Львів", "Київ", "Дніпро", "Г", "В", "Б", "А", "Харків", "Київ", "Львів", "Чернівці"};
        HashSet<String> proba1 = new HashSet<>(List.of(cities));
        LinkedHashSet<String> proba2 = new LinkedHashSet<>(List.of(cities));
        TreeSet<String> proba3 = new TreeSet<>(List.of(cities));
        System.out.println(proba1);
        System.out.println(proba2);
        System.out.println(proba3);
        //Завдання 3
//        List<String> rawLogs = new ArrayList<>();
//        rawLogs.add("192.168.1.10");
//        rawLogs.add("192.169.1.10");
//        rawLogs.add("192.168.2.10");
//        rawLogs.add("192.168.1.30");
//        rawLogs.add("192.167.1.10");
//        rawLogs.add("192.168.2.10");
//        rawLogs.add("192.168.1.30");
//        rawLogs.add("192.168.1.10");
//        System.out.println(rawLogs);
//        System.out.println(deduplicatePreserveOrder(rawLogs));
//    }
//public static List<String> deduplicatePreserveOrder(List<String> input){
//    LinkedHashSet<String> temp = new LinkedHashSet<>();
//    temp.addAll(input);
//    ArrayList<String> result = new ArrayList<>(temp);
//        return result;
//        }
        //Завдання 4


        //Завдання 5


        //Завдання 6
        HashSet<String> proba = new HashSet<>();
        proba.add(null);
        proba.add(null);
        System.out.println(proba.size());
        LinkedHashSet<String> proba4 = new LinkedHashSet<>();
        proba4.add(null);
        proba4.add(null);
        System.out.println(proba4.size());
        TreeSet<String> proba5 = new TreeSet<>();
        try {
            proba5.add(null);
        } catch (NullPointerException e) {
            System.out.println("ошібочка");
        }
        Set<String> acticeCodes = new HashSet<String>();
        acticeCodes.add("245");
        acticeCodes.add("    ");
        acticeCodes.add("1488");
        acticeCodes.add("67");
        registerPromoCode(acticeCodes, "245");
        //Завдання 7


        //Завдання 8


        //Завдання 9
        Set<Integer> a = new HashSet<>(Set.of(1,2,3,4,5));
        Set<Integer> b = new HashSet<>(Set.of(4,5,6,7,8));
        System.out.println(SetMathUtils.union(a,b));
        System.out.println(SetMathUtils.intersection(a,b));
        System.out.println(SetMathUtils.difference(a,b));
        System.out.println(SetMathUtils.symmetricDifference(a,b));
        //Завдання 10
        Set<String> vacantion = new HashSet<>();
        vacantion.add("Java");
        vacantion.add("SQL");
        vacantion.add("Git");
        vacantion.add("Docker");
        vacantion.add("Spring");
        vacantion.add("Python");
        Set<String> candidat1 = new HashSet<>();
        candidat1.add("Java");
        candidat1.add("Git");
        candidat1.add("Python");
        Set<String> neededToLearn1 = new HashSet<>(vacantion);
        neededToLearn1.removeAll(candidat1);
        System.out.println((jaccardSimilarity(vacantion,candidat1) * 100) + "% " + neededToLearn1);
        Set<String> candidat2 = new HashSet<>();
        Set<String> neededToLearn2 = new HashSet<>(vacantion);
        neededToLearn2.removeAll(candidat2);
        System.out.println((jaccardSimilarity(vacantion,candidat2) * 100) + "% " + neededToLearn2);
        Set<String> candidat3 = new HashSet<>();
        candidat3.add("SQL");
        candidat3.add("Docker");
        candidat3.add("Spring");
        candidat3.add("Python");
        Set<String> neededToLearn3 = new HashSet<>(vacantion);
        neededToLearn3.removeAll(candidat3);
        System.out.println((jaccardSimilarity(vacantion,candidat3) * 100) + "% " + neededToLearn3);
        //Завдання 11


        //Завдання 12


        //Завдання 13


        //Завдання 14

        //Завдання 15


        //Завдання 16


        //Завдання 17


        //Завдання 18


        //Завдання 19


        //Завдання 20


        //Завдання 21


        //Завдання 22


        //Завдання 23


        //Завдання 24


        //Завдання 25


        //Завдання 26


        //Завдання 27


        //Завдання 28


        //Завдання 29


        //Завдання 30


        //Завдання 31


        //Завдання 32


        //Завдання 33


        //Завдання 34


        //Завдання 35


        //Завдання 36


        //Завдання 37


        //Завдання 38


        //Завдання 39


        //Завдання 40


    }
}
