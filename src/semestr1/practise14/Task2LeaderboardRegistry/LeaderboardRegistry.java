package semestr1.practise14.Task2LeaderboardRegistry;

import java.util.*;

class LeaderboardRegistry {
    private final Map<String, Integer> playersScores = new HashMap<>();
    private final NavigableMap<Integer, String> rankedPlayers = new TreeMap<>(Collections.reverseOrder());

    public void registerOrUpdatePlayer(String nickname, int newScore) {
        if (nickname == null || nickname.trim().isEmpty()) {
            throw new IllegalArgumentException("Нікнейм гравця не може бути порожнім!");
        }
        if (playersScores.containsKey(nickname)) {
            int oldScore = playersScores.get(nickname);
            rankedPlayers.remove(oldScore);
        }
        playersScores.put(nickname, newScore);
        rankedPlayers.put(newScore, nickname);
    }

    public int getScore(String nickname) {
        return playersScores.getOrDefault(nickname, -1);
    }

    public void printTopPlayers(int limit) {
        List<String> topList = new ArrayList<>();
        int count = 0;
        for (Map.Entry<Integer, String> entry : rankedPlayers.entrySet()) {
            if (count >= limit) {
                break;
            }
            topList.add(entry.getValue() + "=" + entry.getKey());
            count++;
        }
        System.out.println(topList);
    }

    public Map<Integer, String> getPlayersInScoreRange(int maxScore, int minScore) {
        return new TreeMap<>(rankedPlayers.subMap(maxScore, true, minScore, true));
    }

    public Map<String, Integer> getScoresSnapshot() {
        return new HashMap<>(playersScores);
    }

    public NavigableMap<Integer, String> getRankedSnapshot() {
        return new TreeMap<>(rankedPlayers);
    }

    public int getPlayersCount() {
        return playersScores.size();
    }
}