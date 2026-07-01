# Task Manager — учебный проект по Observer Pattern

Простой, но расширяемый менеджер задач. Цель — на практике почувствовать
паттерн **Наблюдатель (Observer)**.

## Идея паттерна

«Один-ко-многим»: когда меняется **Subject**, об этом узнают все
зарегистрированные **Observer**'ы — при этом Subject не знает, кто они и
сколько их. Добавить новую реакцию = добавить нового наблюдателя, **не трогая**
`TaskManager`.

## Роли в этом проекте

| Роль (GoF)       | Класс                                   |
|------------------|------------------------------------------|
| Subject / Observable | `TaskManager` (implements `Subject`) |
| Observer         | `TaskObserver` (интерфейс)               |
| ConcreteObserver | `LoggingObserver`, `StatisticsObserver`  |
| Event / payload  | `TaskEvent` (+ `TaskEventType`)          |

## Порядок заполнения (≈10 минут)

1. `TaskStatus` — готов (enum).
2. `Task` — поля + геттеры/сеттеры.
3. `observer/TaskEventType`, `observer/TaskEvent` — что произошло.
4. `observer/TaskObserver`, `observer/Subject` — контракты.
5. `TaskManager` — реализация субъекта (хранит задачи + наблюдателей, рассылает события).
6. `observers/LoggingObserver`, `observers/StatisticsObserver`.
7. `Main` — собрать и запустить.
8. `TaskManagerTest` — проверить поведение.

## Чеклист правильного Observer (на чём спотыкаются)

- [ ] Сначала меняем состояние, **потом** `notifyObservers(...)`.
- [ ] Не шлём событие, если ничего не изменилось (статус == старому).
- [ ] Рассылка по копии списка / `CopyOnWriteArrayList` (наблюдатель может отписаться в колбэке).
- [ ] Есть `removeObserver` (иначе утечка памяти).
- [ ] Не используем `java.util.Observer/Observable` — они deprecated с Java 9.

## Запуск

- Демо: запустить `Main` (правый клик в IntelliJ → Run).
- Тесты: `mvn test`, либо запуск `TaskManagerTest` прямо в IntelliJ.