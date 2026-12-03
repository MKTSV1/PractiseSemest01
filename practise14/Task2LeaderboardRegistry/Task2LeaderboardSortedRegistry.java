package semestr1.practise14.Task2LeaderboardRegistry;

import java.util.Map;
import java.util.NavigableMap;

    public class Task2LeaderboardSortedRegistry {
        public static void main(String[] args) {
            LeaderboardRegistry registry = new LeaderboardRegistry();

            System.out.println("=============== РЕЙТИНГОВА ТАБЛИЦЯ ГРАВЦІВ (HASHMAP + TREEMAP) ===============");
            System.out.println("[1. РЕЄСТРАЦІЯ 6 ГРАВЦІВ ТА ОНОВЛЕННЯ РАХУНКУ]:");

            registry.registerOrUpdatePlayer("CyberWolf", 1450);
            registry.registerOrUpdatePlayer("NovaStar", 2100);
            registry.registerOrUpdatePlayer("ByteNinja", 1820);
            registry.registerOrUpdatePlayer("PixelQueen", 2480);
            registry.registerOrUpdatePlayer("ShadowFox", 1290);
            registry.registerOrUpdatePlayer("IronByte", 1960);

            System.out.println("  Додано " + registry.getPlayersCount() + " гравців у HashMap (O(1)) та TreeMap з reverseOrder (O(log n)).");

            int oldScore = registry.getScore("ByteNinja");
            int newScore = oldScore + 400;
            registry.registerOrUpdatePlayer("ByteNinja", newScore);
            System.out.printf("  ⬆️ Оновлено рахунок гравця 'ByteNinja': %d -> %d (старий ключ %d видалено з TreeMap)%n",
                    oldScore, newScore, oldScore);

            System.out.println("\n[2. МИТТЄВИЙ ПОШУК БАЛІВ ЗА НІКНЕЙМОМ (HASHMAP, O(1))]:");
            System.out.println("  Бали гравця 'NovaStar':    " + registry.getScore("NovaStar"));
            int ghostScore = registry.getScore("GhostPlayer");
            System.out.println("  Бали гравця 'GhostPlayer': " + ghostScore + (ghostScore == -1 ? " (гравця не знайдено)" : ""));

            System.out.println("\n[3. ВІДСОРТОВАНИЙ РЕЙТИНГ ТА НАВІГАЦІЯ (TREEMAP, O(log n))]:");
            NavigableMap<Integer, String> ranked = registry.getRankedSnapshot();
            System.out.println("  Повний рейтинг за спаданням (" + ranked.size() + " гравців):");
            int place = 1;
            for (Map.Entry<Integer, String> entry : ranked.entrySet()) {
                System.out.printf("    #%d | %-10s - %d балів%n", place++, entry.getValue(), entry.getKey());
            }

            Map.Entry<Integer, String> first = ranked.firstEntry();
            Map.Entry<Integer, String> last = ranked.lastEntry();
            System.out.printf("  Лідер турніру (firstEntry):   %s (%d)%n", first.getValue(), first.getKey());
            System.out.printf("  Останнє місце (lastEntry):    %s (%d)%n", last.getValue(), last.getKey());

            System.out.print("  🎯 ТОП-3 гравців:           ");
            registry.printTopPlayers(3);

            Map<Integer, String> rangeMap = registry.getPlayersInScoreRange(2300, 1800);
            System.out.println("  Діапазон балів [2300 .. 1800] (subMap): " + rangeMap + " (" + rangeMap.size() + " гравці)");

            System.out.println("\n[4. ПЕРЕВІРКА NULL-КЛЮЧА В TREEMAP ТА ЗАХИСНОЇ КОПІЇ]:");
            try {
                ranked.put(null, "Test");
            } catch (NullPointerException e) {
                System.out.println("  Спроба treeMap.put(null, \"Test\") перехоплена -> NullPointerException!");
            }

            System.out.println("  Спроба злому через getScoresSnapshot().put(\"HACKER\", 99999)...");
            Map<String, Integer> snapshot = registry.getScoresSnapshot();
            snapshot.put("HACKER", 99999);

            System.out.println("  Чи з'явився 'HACKER' у реєстрі? getScore(\"HACKER\") = " + registry.getScore("HACKER")
                    + " | Реальний розмір реєстру: " + registry.getPlayersCount() + " (Захисна копія працює!)");
            System.out.println("============================================================================");
        }
    }