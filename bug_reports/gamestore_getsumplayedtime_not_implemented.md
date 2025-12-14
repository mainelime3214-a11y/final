### 4. Файл: `gamestore_getsumplayedtime_not_implemented.md`

```markdown
### Баг-репорт: Метод GameStore.getSumPlayedTime() не реализован

| Поле | Значение |
| :--- | :--- |
| **Статус** | OPEN |
| **Приоритет** | High |
| **Исполнитель** | [Укажите ваш никнейм] |
| **Класс/Метод** | `GameStore.java`, `getSumPlayedTime()` |

#### Описание
Метод `getSumPlayedTime()` не содержит логики суммирования общего времени игры, проведенного всеми игроками, и всегда возвращает `0`.

#### Шаги воспроизведения
1.  Создать `GameStore`.
2.  Вызвать `store.addPlayTime("Player1", 5)`.
3.  Вызвать `store.addPlayTime("Player2", 10)`.
4.  Вызвать `store.getSumPlayedTime()`.

#### Ожидаемый результат
Метод должен вернуть 15.

#### Фактический результат
Метод возвращает 0.

#### Код с ошибкой
```java
// GameStore.java, строка 59
return 0;
Ссылка на тест
[См. shouldCalculateTotalPlayedTime в GameStoreTest.java]