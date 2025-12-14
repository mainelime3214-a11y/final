### 6. Файл: `player_play_not_installed_no_exception.md`

```markdown
### Баг-репорт: Player.play() не выбрасывает исключение для неустановленной игры

| Поле | Значение |
| :--- | :--- |
| **Статус** | OPEN |
| **Приоритет** | Высокий |
| **Исполнитель** | [Укажите ваш никнейм] |
| **Класс/Метод** | `Player.java`, `play(Game, int)` |

#### Описание
Метод `play(Game, int)` не проверяет, была ли игра установлена, и не выбрасывает `RuntimeException`, как того требует техническое задание.

#### Шаги воспроизведения
1.  Создать `Player` и `Game`.
2.  НЕ вызывать `player.installGame(game)`.
3.  Вызвать `player.play(game, 10)`.

#### Ожидаемый результат
Должно быть выброшено `RuntimeException`.

#### Фактический результат
Код выполняется без исключения, что приводит к некорректным данным или потенциальному `NullPointerException`.

#### Код с ошибкой
```java
// Player.java, строка 26
game.getStore().addPlayTime(name, hours);
if (playedTime.containsKey(game)) {
// ...
Ссылка на тест
[См. shouldThrowExceptionIfGameNotInstalled в PlayerTest.java]