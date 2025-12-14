// src/main/java/ru/netology/Player.java
package ru.netology;

import java.util.HashMap;
import java.util.Map;

public class Player {
    private String name;
    private Map<Game, Integer> playedTime = new HashMap<>();

    public Player(String name) {
        this.name = name;
    }

    // ... (Геттеры и т.д.)

    public void installGame(Game game) {
        // ИСПРАВЛЕНИЕ 1: Добавляем игру, только если ее нет
        if (!playedTime.containsKey(game)) {
            playedTime.put(game, 0);
        }
    }

    public int play(Game game, int hours) {
        // ИСПРАВЛЕНИЕ 2: Проверка установки и выбрасывание исключения
        if (!playedTime.containsKey(game)) {
            throw new RuntimeException("Игра не установлена!");
        }

        // ИСПРАВЛЕНИЕ 3: Корректное суммирование времени
        int currentHours = playedTime.getOrDefault(game, 0);
        int newTotalHours = currentHours + hours;
        playedTime.put(game, newTotalHours);

        // Сообщаем GameStore
        game.getStore().addPlayTime(name, hours);

        return newTotalHours;
    }

    public int sumGenre(String genre) {
        int sum = 0;
        for (Game game : playedTime.keySet()) {
            if (game.getGenre().equals(genre)) {
                // ИСПРАВЛЕНИЕ 4: Убран неверный else
                sum += playedTime.get(game);
            }
        }
        return sum;
    }

    public Game mostPlayerByGenre(String genre) {
        Game mostPlayedGame = null;
        int maxTime = -1;

        // ИСПРАВЛЕНИЕ 5: Реализация поиска
        for (Map.Entry<Game, Integer> entry : playedTime.entrySet()) {
            Game game = entry.getKey();
            int time = entry.getValue();

            if (game.getGenre().equals(genre)) {
                if (time > maxTime) {
                    maxTime = time;
                    mostPlayedGame = game;
                }
            }
        }
        return mostPlayedGame;
    }
}