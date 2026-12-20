## Структура проекта

| Модуль             | Назначение                                                                                                                                                                                                           |
|--------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| **`core-common`**  | Модуль конфигурации. Содержит базовые настройки Spring Context, загрузку свойств (`@ConfigurationProperties`) и общие утилиты.                                                                                       |
| **`core-rest`**    | Базовый слой для отправки REST-запросов. Содержит обёртку над Rest Assured (`Rest`) и интеграцию с Allure.                                                                                                           |
| **`core-ui`**      | Представляет собой фундамент для написания UI-автотестов. Он инкапсулирует в себе настройки окружения, <br/> инициализацию браузеров, а также предоставляет базовые классы для реализации паттерна Page Object Model |
| **`fakestoreapi`** | Модуль с бизнес-логикой тестирования. Содержит сервис `FakeStoreApiRestService`, тестовые данные, DTO и сами api-тесты.                                                                                              |
| **`hw4-7`**        |                                                                                                                                                                                                                      |


# Homework №1

## 🔌 Тестируемые эндпоинты FakeStoreAPI

### Пользователи (`/users`)

| Метод | Эндпоинт | Описание |
|---|---|---|
| `GET` | `/users` | Получить список всех пользователей |
| `POST` | `/users` | Добавить нового пользователя |
| `PUT` | `/users/{id}` | Обновить пользователя по ID |
| `DELETE` | `/users/{id}` | Удалить пользователя по ID |

### Аутентификация (`/auth`)

| Метод | Эндпоинт | Описание |
|---|---|---|
| `POST` | `/auth/login` | Аутентификация пользователя и получение JWT-токена |

```bash
# Скнировать проект

# Собрать проект
mvn clean install -Dmaven.test.skip=true

# Запустить тесты
mvn test -pl fakestoreapi

# Запустить сервер allure с результами тестов
mvn allure:serve
```

# Homework №4

```bash
# Скнировать проект

# Собрать проект
mvn clean install -Dmaven.test.skip=true

# Запустить тесты
mvn test -pl hw4-7 -Dtest=TestConfig

# Запустить сервер allure с результами тестов
mvn allure:serve
```

# Homework №5

```bash
# Скнировать проект

# Собрать проект
mvn clean install -Dmaven.test.skip=true

# Запустить тесты
mvn test -pl hw4-7 -Dtest=SauceDemoTests
#Запуск по тегам, например
mvn test -Dgroups=ui
mvn test -Dgroups=api
mvn test -Dgroups=sidebar

# Запустить сервер allure с результами тестов
mvn allure:serve
```

# Homework №9 - Мобильтые автотесты на Appium

## Установка

1. Склонировать или распаковать проект
2. Добавить в `resources/apk` apk-файл VK Video (com.vk.video) версии 2.2 и назвать его vkvideo-2_2.apk, 
либо поменять наименование в классе VkVideoTests.
3. Убедиться, что файл `resources/config/application.properties` заполнен в соответствии желаемым настрйокам
4. Собрать проект `mvn clean install -DskipTests=true`
5. Запустить тесты одним из вариантов:
`mvn test -pl hw9`, 
`mvn test -Dgroups=android`

## Тесты

#### В папке `hw9/src/test/java/ru/sergeev/hw9` расположены тестовые классы
- `VkVideoTests` - автотесты на мобильное приложение 'ВК Видео'

## Дополнительно

После выполнения тестов можно сгенерировать отчет командой `mvn allure:serve`

#### Примеры пройденных тестов из отчета находятся в папке `resources/png/`

![Запуск приложения](hw9/src/main/resources/png/Запуск_приложения.png)
![ВК_Видео №1](hw9/src/main/resources/png/ВК_Видео_№1.png)
![ВК_Видео №2](hw9/src/main/resources/png/ВК_Видео_№2.png)
