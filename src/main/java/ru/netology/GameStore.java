// src/main/java/ru/netology/GameStore.java
package ru.netology;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GameStore {
    private List<Game> games = new ArrayList<>();
    private Map<String, Integer> playedTime = new HashMap<>();

    public Game publishGame(String title, String genre) {
        Game game = new Game(title, genre, this);
        games.add(game);
        return game;
    }

    public boolean containsGame(Game game) {
        // ИСПРАВЛЕНИЕ 1: Использование стандартного метода List.contains()
        return games.contains(game);
    }

    public void addPlayTime(String playerName, int hours) {
        // ИСПРАВЛЕНИЕ 2: Корректное суммирование с использованием getOrDefault
        int currentHours = playedTime.getOrDefault(playerName, 0);
        playedTime.put(playerName, currentHours + hours);
    }

    public String getMostPlayer() {
        String bestPlayer = null;
        // ИСПРАВЛЕНИЕ 3: Используем 0 или -1 для корректной инициализации
        int mostTime = 0;

        for (String playerName : playedTime.keySet()) {
            int playerTime = playedTime.get(playerName);
            if (playerTime > mostTime) {
                mostTime = playerTime;
                bestPlayer = playerName;
            }
        }
        return bestPlayer;
    }

    public int getSumPlayedTime() {
        int sum = 0;
        // ИСПРАВЛЕНИЕ 4: Реализация суммирования всех значений
        for (int time : playedTime.values()) {
            sum += time;
        }
        return sum;
    }
}