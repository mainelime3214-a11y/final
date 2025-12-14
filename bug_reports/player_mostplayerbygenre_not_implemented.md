### 9. Файл: `player_mostplayerbygenre_not_implemented.md`

```markdown
### Баг-репорт: Метод Player.mostPlayerByGenre() не реализован

| Поле | Значение |
| :--- | :--- |
| **Статус** | OPEN |
| **Приоритет** | Высокий |
| **Исполнитель** | [Укажите ваш никнейм] |
| **Класс/Метод** | `Player.java`, `mostPlayerByGenre(String)` |

#### Описание
Метод `mostPlayerByGenre(String)` не содержит логики поиска самой популярной игры по жанру и всегда возвращает `null`.

#### Шаги воспроизведения
1.  Установить несколько игр жанра 'Аркады'.
2.  Поиграть в эти игры разное количество часов.
3.  Вызвать `player.mostPlayerByGenre("Аркады")`.

#### Ожидаемый результат
Метод должен вернуть объект `Game`, в которую было сыграно больше всего часов.

#### Фактический результат
Метод возвращает `null`.

#### Код с ошибкой
```java
// Player.java, строка 48
public Game mostPlayerByGenre(String genre) {
    return null;
}
Ссылка на тест
[См. shouldReturnMostPlayedGameByGenre в PlayerTest.java]