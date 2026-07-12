# 🧪 Автоматизация тестирования (Java + Selenium + REST Assured)

Проект для демонстрации навыков автоматизации тестирования веб-приложений и API.  
Реализованы UI-тесты (Selenium WebDriver), API-тесты (REST Assured), проверки базы данных (SQL) и интеграция с CI/CD.


## 📌 О проекте

Проект создан в рамках стажировки по автоматизации тестирования.  
Включает:

- ✅ UI-автотесты (Selenium WebDriver + TestNG)
-  API-тесты (REST Assured)- в разработке  https://github.com/Liseikinatatiana/Sogaz-API-Tests
-  Проверки базы данных (SQL)- в разработке
- ✅ Allure-отчёты (с шагами, скриншотами, видео)
- CI/CD (GitLab CI / ci. yml -демонстрация)- в разработке
- ✅ Page Object Model
- ✅ DataProvider для тестовых данных


## 🛠️ Стек технологий

| Компонент | Технология |
| :--- | :--- |
| **Язык** | Java 17 |
| **Тестовый фреймворк** | TestNG |
| **UI-тестирование** | Selenium WebDriver |
| **API-тестирование** | REST Assured |
| **Базы данных** | SQL (JDBC) |
| **Паттерн** | Page Object Model |
| **Сборка** | Maven |
| **Отчёты** | Allure |
| **CI/CD** | GitLab CI / Jenkins |
| **Система контроля версий** | Git, GitHub |


## 📁 Структура проекта
src/
├── main/java/
│   ├── pages/          # Page Object'ы (локаторы + методы)
│   │   ├── SogazPage
│   │   ├── AuthPage
│   │   ├── PolicyPage
│   │   ├── AddPage
│   │   ├── TravelPage
│   │   └── AbroadPage
│   ├── enums/          # Константы (названия страниц, страны)
│   └── utils/          # Утилиты
│       ├── AllureUtils       # Скриншоты при падении
│       ├── TestListener      # Логирование + скриншоты
│       └── LoginDataProvider # Данные для тестов (DataProvider)
└── test/java/
└── tests/          # Тестовые классы
├── BaseTest         # Настройка драйвера
├── AuthTest         # Авторизация
├── TravelTest       # Путешествия
├── AbroadTest       # Расчёт страховки
└── AddTest          # Поиск полиса

```

## 🚀 Как запустить проект

### 1. Клонировать репозиторий
```bash
git clone https://github.com/ваш-логин/Sogaz.git
cd Sogaz
```

2. Установить зависимости

```bash
mvn clean install
```

3. Запустить все тесты

```bash
mvn clean test
```

4. Открыть Allure-отчёт

```bash
mvn allure:serve
```

---

📊 Allure-отчёт

После запуска тестов Allure формирует отчёт с:

· ✅ Статусом каждого теста
· ⏱️ Временем выполнения
· 📝 Шагами с описанием
· 📷 Скриншотами при падении
· 📂 Вложениями (логи, тело запросов/ответов)

---

🧪 Примеры тестов

UI-тест (авторизация)

```java
@Test(dataProvider = "loginData", dataProviderClass = LoginDataProvider.class)
public void checkLoginScenarios(String email, String password, String expectedResult) {
    sogazPage.open();
    sogazPage.clickLoginButton();
    authPage.login(email, password);
    // Проверка результата
}
```

API-тест (пример)

```java
@Test
public void testApiEndpoint() {
    given()
        .spec(requestSpec)
        .body(request)
    .when()
        .post("/api/endpoint")
    .then()
        .statusCode(200)
        .body("success", equalTo(true));
}
```

SQL-проверка (пример)

```java
@Test
public void testDatabase() {
    String query = "SELECT COUNT(*) FROM policies WHERE user_id = '123'";
    int count = jdbcTemplate.queryForObject(query, Integer.class);
    assertTrue(count > 0);
}
```

---

📌 Планы по улучшению

· Добавить параллельный запуск тестов (TestNG parallel)
· Настроить кросс-браузерное тестирование (Chrome, Firefox, Edge)
· Реализовать логирование через Log4j
· Расширить API-тесты

---

👤 Обо мне

Имя: Татьяна
Стажировка: Автоматизация тестирования (Java + Selenium + REST Assured)
Стаж работы: 10 лет (в декрете)

📧 Email: 89168331085@mail.ru
📱 Телефон: +7 (916)833-10-85
🔗 LinkedIn: linkedin.com/in/Liseikinatatiana
🐙 GitHub: github.com/Liseikinatatiana

---

📜 Лицензия

Учебный проект. Все права на сайт СОГАЗ принадлежат их владельцам.

---

⭐ Благодарность

Спасибо, что уделили время просмотру моего проекта! Буду рада обратной связи.
