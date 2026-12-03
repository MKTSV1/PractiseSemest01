package semestr1.practise14;

import java.util.*;

public class practise14 {
    public static void main(String[] args) {
        //Завдання 1
        HashMap<String,Integer> proba = new HashMap<>();
        LinkedHashMap<String,Integer> proba1 = new LinkedHashMap<>();
        TreeMap<String,Integer> proba2 = new TreeMap<>();
proba.put("Київ",2950);
proba.put("Одеса",1010);
proba.put("Дніпро",980);
proba.put("Харків",1420);
proba.put("Вінниця",370);
        proba1.put("Київ",2950);
        proba1.put("Одеса",1010);
        proba1.put("Дніпро",980);
        proba1.put("Харків",1420);
        proba1.put("Вінниця",370);
        proba2.put("Київ",2950);
        proba2.put("Одеса",1010);
        proba2.put("Дніпро",980);
        proba2.put("Харків",1420);
        proba2.put("Вінниця",370);
        System.out.println(proba); //на рандом
        System.out.println(proba1); //по-порядку додавання до колекції
        System.out.println(proba2); //Від А до Я
        //Завдання 2
LinkedHashMap<String,Double> proba3 = new LinkedHashMap<>();
proba3.put("Майонез",25.5);
proba3.put("Сметана",30.6);
proba3.put("Йогурт", 27.8);
proba3.put("Творог", 60.6);
proba3.put("Кефір", 29.0);
        System.out.println(proba3.keySet());
        System.out.println(proba3.values());
        System.out.println(proba3.entrySet());
        double maxValue = -1;
        for(Map.Entry<String,Double> entry : proba3.entrySet()){
            if (maxValue < entry.getValue()){
                maxValue = entry.getValue();
            }
        }
        System.out.println(maxValue);
        System.out.println(proba3 instanceof Map);
        System.out.println(proba3 instanceof Collection);
        //Завдання 3
Map<String,String> accessMap = new LinkedHashMap<>(16,0.75f,true);
        accessMap.put("home", "Головна сторінка");
        accessMap.put("catalog", "Каталог товарів");
        accessMap.put("cart", "Кошик покупок");
        accessMap.put("profile", "Профіль користувача");
        System.out.println("Початковий порядок ключів: " + accessMap.keySet());
        accessMap.get("home");
        accessMap.get("catalog");
        System.out.println("Після get(\"home\") та get(\"catalog\"): " + accessMap.keySet());
        //Завдання 4


        //Завдання 5


        //Завдання 6


        //Завдання 7


        //Завдання 8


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
