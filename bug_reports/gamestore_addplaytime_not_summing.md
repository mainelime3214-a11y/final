### 2. Файл: `gamestore_addplaytime_not_summing.md`

```markdown
### Баг-репорт: Не суммируется время в GameStore.addPlayTime()

| Поле | Значение |
| :--- | :--- |
| **Статус** | OPEN |
| **Приоритет** | High |
| **Исполнитель** | [Укажите ваш никнейм] |
| **Класс/Метод** | `GameStore.java`, `addPlayTime(String, int)` |

#### Описание
Если игрок уже существует в `playedTime`, код не суммирует новые часы, а записывает старое значение, игнорируя параметр `hours`.

#### Шаги воспроизведения
1.  Создать `GameStore`.
2.  Вызвать `store.addPlayTime("Player1", 5)`.
3.  Вызвать `store.addPlayTime("Player1", 10)`.

#### Ожидаемый результат
Суммарное время для "Player1" должно быть 15 часов.

#### Фактический результат
Суммарное время для "Player1" остается 5 часов.

#### Код с ошибкой
```java
// GameStore.java, строка 38
playedTime.put(playerName, playedTime.get(playerName));
Ссылка на тест
[См. shouldSumPlayTimeForExistingPlayer в GameStoreTest.java]

