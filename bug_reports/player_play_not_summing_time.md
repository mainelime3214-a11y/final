### 7. Файл: `player_play_not_summing_time.md`

```markdown
### Баг-репорт: Player.play() не суммирует новое время игры

| Поле | Значение |
| :--- | :--- |
| **Статус** | OPEN |
| **Приоритет** | Высокий |
| **Исполнитель** | [Укажите ваш никнейм] |
| **Класс/Метод** | `Player.java`, `play(Game, int)` |

#### Описание
Если игра уже установлена, логика обновления времени неверна: код записывает старое время (`playedTime.get(game)`) и игнорирует новое время (`hours`), вместо того чтобы их суммировать.

#### Шаги воспроизведения
1.  Установить игру: `player.installGame(game)`.
2.  Поиграть: `player.play(game, 5)`.
3.  Поиграть еще: `player.play(game, 10)`.

#### Ожидаемый результат
Метод должен вернуть 15 (5 + 10).

#### Фактический результат
Метод возвращает 5 (или старое время).

#### Код с ошибкой
```java
// Player.java, строка 29
if (playedTime.containsKey(game)) {
    playedTime.put(game, playedTime.get(game));
} else {
    playedTime.put(game, hours);
}
Ссылка на тест
[См. shouldSumHoursCorrectlyInPlay в PlayerTest.java]