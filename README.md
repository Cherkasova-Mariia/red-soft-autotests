# Проект по автоматизации тестовых сценариев для сайта компании Red Soft

> РЕД СОФТ осуществляет
деятельность в сфере
государственной информатизации
Российской Федерации
---

## Содержание:

--- 

---

## Технологии и инструменты:

<img src="images/logo/Intelij_IDEA.svg" width="40" height="40" alt="IDEA"/> <img src="images/logo/Java.svg" width="40" height="40" alt="Java"/> <img src="images/logo/Github.svg" width="40" height="40" alt="GitHub"/> <img src="images/logo/JUnit5.svg" width="40" height="40" alt="JUnit 5"/> <img src="images/logo/Gradle.svg" width="40" height="40" alt="Gradle"/> <img src="images/logo/Selenide.svg" width="40" height="40" alt="Selenide"/> <img src="images/logo/Selenoid.svg" width="40" height="40" alt="Selenoid"/> <img src="images/logo/Allure.svg" width="40" height="40" alt="Allure"/> <img src="images/logo/Allure2.svg" width="40" height="40" alt="Allure TestOps"/> <img src="images/logo/Jenkins.svg" width="40" height="40" alt="Jenkins"/> <img src="images/logo/Jira.svg" width="40" height="40" alt="Jira"/>

---




## Примеры автоматизированных тест-кейсов:

--- 

- ***Проверка того, что главная страница открывается, заголовок содержит 'РЕД СОФТ'***
- ***Проверка того, что на главной странице упоминается флагманский продукт 'РЕД ОС'***
- ***Проверка того, что на главной странице указано '20 лет разработки'***
- ***Проверка того, что на главной странице присутствует ссылка на раздел 'О компании'***
- ***Проверка того, что на главной странице есть упоминание 'Российское программное обеспечение'***
- ***Проверка того, что на странице контактов указан телефон компании***

---

## Сборка в Jenkins

---

### Параметры сборки в Jenkins:

- _environment (окружение: IFT, PSI, PROD, по умолчанию IFT)_
- _browser (браузер, по умолчанию chrome)_
- _browser_version (версия браузера, по умолчанию latest (последняя)_
- _browser_size (размер окна браузера, по умолчанию 1920x1080)_
- _headless (без открытия браузера, по умолчанию false)_
- _baseUrl (адрес тестируемого веб-сайта, по умолчанию https://www.red-soft.ru/ru/)_
- _remote (хост удалённого сервера Selenoid, например selenoid.qa.guru)_

## Запуск из терминала

---

___Локальный запуск:___

```
./gradlew clean test
```

___Удалённый запуск через Jenkins:___

```
clean test
"-DENV=${environment}"
"-Dbrowser=${browser}"
"-DbrowserVersion=${browser_version}"
"-DbrowserSize=${browser_size}"
"-Dheadless=${headless}"
"-DbaseUrl=${baseUrl}"

```

---

[Отчёт последней сборки в Jenkins](https://jenkins.qa.guru/job/44_Mashechka_Ch_ui_tests_Red_Soft_new/14/allure/)

### Основная страница отчёта


### Тест-кейсы 


### Графики


---


[Запуск тестов в Allure TestOps](https://allure.qa.guru/project/5461)

### Allure TestOps Dashboard


---


## Интеграция с Jira


---


## Уведомление в Telegram при помощи бота

---

## Примеры видео выполнения тестов на Selenoid

---



