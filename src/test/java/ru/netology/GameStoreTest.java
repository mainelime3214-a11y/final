package ru.netology;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GameStoreTest {

    GameStore store;
    Game game1;
    Game game2;

    @BeforeEach
    public void setup() {
        store = new GameStore();
        game1 = store.publishGame("Игра1", "Стратегия");
        game2 = store.publishGame("Игра2", "РПГ");
    }

    // --- Тесты на Дефекты GameStore ---

    // Дефект 1: Проверка некорректной логики containsGame()
    @Test
    public void shouldReturnTrueIfGameContained() {
        // Должен пройти, но падает на бажном коде
        assertTrue(store.containsGame(game1), "Дефект 1: containsGame не находит игру с индексом 0");
    }

    // Дефект 2 и 5: Проверка, что addPlayTime() не суммирует и что getSumPlayedTime() работает
    @Test
    public void shouldSumPlayTimeForExistingPlayer() {
        store.addPlayTime("Player1", 5);
        store.addPlayTime("Player1", 10);
        store.addPlayTime("Player2", 7);

        int expected = 22; // 5 + 10 + 7
        // Падает, так как addPlayTime не суммирует (дает 5 + 7 = 12) и getSumPlayedTime() не реализован (дает 0)
        assertEquals(expected, store.getSumPlayedTime(), "Дефекты 2 и 4: Время не суммируется и/или метод суммы не работает");
    }

    // Дефект 3: Проверка, что getMostPlayer() находит игрока с 1 часом
    @Test
    public void shouldFindMostPlayerIfTimeIsOneHour() {
        store.addPlayTime("PlayerA", 1);
        store.addPlayTime("PlayerB", 0);

        // Падает, так как mostTime = 1 и 1 > 1 не выполняется
        assertEquals("PlayerA", store.getMostPlayer(), "Дефект 3: Не находит игрока с 1 часом");
    }
}