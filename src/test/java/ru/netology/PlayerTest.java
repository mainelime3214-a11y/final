// src/test/java/ru/netology/PlayerTest.java
package ru.netology;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PlayerTest {

    GameStore store;
    Player player;
    Game gameArcade1;
    Game gameArcade2;
    Game gameStrategy;

    @BeforeEach
    public void setup() {
        store = new GameStore();
        player = new Player("Ivan");
        gameArcade1 = store.publishGame("Arcade Game 1", "Аркады");
        gameArcade2 = store.publishGame("Arcade Game 2", "Аркады");
        gameStrategy = store.publishGame("Strategy Game", "Стратегия");

        player.installGame(gameArcade1);
        player.installGame(gameStrategy);
    }

    // --- Тесты на Дефекты Player ---

    // Дефект 1: Проверка сброса времени при повторной установке
    @Test
    public void shouldNotResetPlayedTimeOnReinstall() {
        player.play(gameArcade1, 5); // 5 часов

        // Повторная установка, которая СБРАСЫВАЕТ время (Дефект 1)
        player.installGame(gameArcade1);

        // Играем 1 час (Дефект 3: play не суммирует, а записывает новое время 1)
        int totalHours = player.play(gameArcade1, 1);

        // Если бы баги 1 и 3 были исправлены, результат был бы 6. Сейчас он 1.
        int expected = 6;
        assertNotEquals(1, totalHours, "Дефект 1: Время сбросилось при повторной установке");
    }

    // Дефект 2: Должен выбрасывать исключение, если игра не установлена
    @Test
    public void shouldThrowExceptionIfGameNotInstalled() {
        Game uninstalledGame = store.publishGame("Unknown", "Strategy");

        // Должно быть исключение, но на бажном коде его нет
        assertThrows(RuntimeException.class, () -> {
            player.play(uninstalledGame, 10);
        }, "Дефект 2: Должно быть RuntimeException при игре в неустановленную игру");
    }

    // Дефект 3: Проверка некорректного суммирования времени в play()
    @Test
    public void shouldSumHoursCorrectlyInPlay() {
        player.play(gameArcade1, 5); // 5
        int totalHours = player.play(gameArcade1, 7); // + 7

        int expected = 12;
        // Падает, так как play() возвращает старое время (5)
        assertEquals(expected, totalHours, "Дефект 3: Время игры не суммируется корректно");
    }

    // Дефект 4: Проверка сброса суммы в sumGenre()
    @Test
    public void shouldSumGenreCorrectlyIgnoringOtherGenres() {
        player.play(gameArcade1, 5);
        player.play(gameStrategy, 10); // Игра другого жанра, сбросит сумму
        player.play(gameArcade1, 5);

        int expected = 10; // 5 + 5
        // Падает, так как из-за gameStrategy сумма сбрасывается в 0.
        int actual = player.sumGenre("Аркады");

        assertEquals(expected, actual, "Дефект 4: Сумма сбрасывается при нахождении игры другого жанра");
    }

    // Дефект 5: mostPlayerByGenre() должен возвращать самую популярную игру жанра
    @Test
    public void shouldReturnMostPlayedGameByGenre() {
        player.installGame(gameArcade2);
        player.play(gameArcade1, 2);
        player.play(gameArcade2, 5);

        Game expected = gameArcade2;
        // Падает, так как текущая реализация возвращает null
        assertEquals(expected, player.mostPlayerByGenre("Аркады"), "Дефект 5: Метод не реализован");
    }
}