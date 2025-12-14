### Баг-репорт: Некорректная проверка наличия игры в GameStore.containsGame()

| Поле | Значение |
| :--- | :--- |
| **Статус** | OPEN |
| **Приоритет** | High |
| **Исполнитель** | [Укажите ваш никнейм] |
| **Класс/Метод** | `GameStore.java`, `containsGame(Game)` |

#### Описание
Метод `containsGame` не находит игру в каталоге. Логика цикла (`for (int i = 1; i < games.size(); i++)`) неверна: пропускается первый элемент коллекции (индекс 0) и является избыточной для проверки наличия в `List`.

#### Шаги воспроизведения
1.  Создать `GameStore` и опубликовать игру 'Game1'.
2.  Вызвать `store.containsGame(Game1)`.

#### Ожидаемый результат
`store.containsGame(Game1)` возвращает `true`.

#### Фактический результат
`store.containsGame(Game1)` возвращает `false`.

#### Код с ошибкой
```java
// GameStore.java, строка 23
for (int i = 1; i < games.size(); i++) {
    if (games.get(i - 1).equals(game)) {
        return true;
    }
}

Ссылка на тест
[См. shouldReturnTrueIfGameContained в GameStoreTest.java]
