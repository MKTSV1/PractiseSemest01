package semestr1.practise13;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;

public class practise13 {
    public static double convertToUah(HashMap<String,Double> rates, String currency, double amount){
        if (!rates.containsKey(currency)){
            System.out.println("Попередження");
            return 0;
        }
        return amount * rates.get(currency);
    }
    public static String translate(HashMap<String,String> dict, String word){
        if (word == null){
            return "Невідомо";
        }
        word = word.trim().toLowerCase();
        return dict.getOrDefault(word,"Переклад не знайдено");
    }
    public static void main(String[] args) {
        //Завдання 1
        HashMap<String,String> phoneBook = new HashMap<>();
        phoneBook.put("Олег", "+380148892");
        phoneBook.put("Анна", "+794305646");
        phoneBook.put("Максим", "+6767676767");
        phoneBook.put("Ірина", "+3809965732");
        System.out.println(phoneBook.get("Анна"));
        System.out.println(phoneBook.get("Тарас"));
        phoneBook.put("Олег", "+3809999999");
        System.out.println(phoneBook.get("Олег"));
        phoneBook.remove("Максим");
        System.out.println(phoneBook.get("Максим"));
        System.out.println(phoneBook.size());
        System.out.println(phoneBook);
        //Завдання 2
        HashMap<String, Double> currencyRates = new HashMap<>();
currencyRates.put("USD",41.2);
currencyRates.put("EUR", 44.8);
currencyRates.put("GBP", 52.1);
        System.out.println(currencyRates.getOrDefault("PLN",0.0));
        System.out.println(currencyRates.containsValue(44.8));
        System.out.println(convertToUah(currencyRates,"GBP",100));
        //Завдання 3
HashMap<String, String> settings = new HashMap<>();
settings.put("theme","dark");
settings.put("lang","uk");
settings.putIfAbsent("theme","light");
settings.putIfAbsent("frontSize","14");
        System.out.println(settings);
        settings.replace("lang","eng");
        settings.replace("missingKey","123");
        System.out.println(settings);
        //Завдання 4
HashMap<String, String> dict = new HashMap<>();
dict.put("apple","яблуко");
dict.put("book","книга");
dict.put("pen","ручка");
        System.out.println(translate(dict," ApplE"));
        //Завдання 5


        //Завдання 6


        //Завдання 7
HashMap<String, Integer> grades = new HashMap<>();
grades.put("Англійська",60);
grades.put("Java", 80);
grades.put("ГДК",40);
grades.put("СПАК", 86);
grades.put("КПІС",84);
        System.out.println(grades.keySet());
        System.out.println(grades.values());
        System.out.println(grades.entrySet());
        //Завдання 8
HashMap<String, Double> menu = new HashMap<>();
menu.put("Борщ",200.0);
menu.put("Олів'є", 112.7);
menu.put("Вареники", 150.0);
menu.put("Котлета по-Києвські", 60.5);
menu.put("Окрошка",200.0);
menu.put("Шашлик",35.0);
String maxDish = null;
Double maxPrice = -1.0;
String minDish = null;
Double minPrice = Double.MAX_VALUE;
Double totalSum = 0.0;
for(Map.Entry<String,Double> entry : menu.entrySet()){
    String dish = entry.getKey();
    Double price = entry.getValue();
    if (price > maxPrice){
        maxPrice = price;
        maxDish = dish;
    }
    if (price < minPrice){
        minPrice = price;
        minDish = dish;
    }
    totalSum += price;
}
        System.out.println(minDish + " " + minPrice);
        System.out.println(maxDish + " " + maxPrice);
        System.out.println(totalSum / menu.size());
        //Завдання 9


        //Завдання 10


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
