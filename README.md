# Проект по автоматизации тестовых сценариев для сайта компании Red Soft

> Компания РЕД СОФТ осуществляет
деятельность в сфере
государственной информатизации
Российской Федерации
---

## Содержание:

---

- [Технологии и инструменты](#технологии-и-инструменты)
- [Примеры автоматизированных тест-кейсов](#примеры-автоматизированных-тест-кейсов)
- [Сборка в Jenkins](#сборка-в-jenkins)
- [Запуск из терминала](#запуск-из-терминала)
- [Allure отчет](#allure-отчет)
- [Интеграция с Allure TestOps](#интеграция-с-allure-testops)
- [Интеграция с Jira](#интеграция-с-jira)
- [Уведомление в Telegram при помощи бота](#уведомление-в-telegram-при-помощи-бота)
- [Примеры видео выполнения тестов на Selenoid](#примеры-видео-выполнения-тестов-на-selenoid)

---

## Технологии и инструменты:

<img src="images/logo/intellij.svg" width="40" height="40" alt="IDEA"/>
<img src="images/logo/java.svg" width="40" height="40" alt="IDEA"/>
<img src="images/logo/github.svg" width="40" height="40" alt="IDEA"/>
<img src="images/logo/junit5.svg" width="40" height="40" alt="IDEA"/>
<img src="images/logo/Allure.svg" width="40" height="40" alt="IDEA"/>
<img src="images/logo/Allure2.svg" width="40" height="40" alt="IDEA"/>
<img src="images/logo/Jenkins.svg" width="40" height="40" alt="IDEA"/>
<img src="images/logo/Jira.svg" width="40" height="40" alt="IDEA"/>
<img src="images/logo/Selenide.svg" width="40" height="40" alt="IDEA"/>
<img src="images/logo/Selenoid.svg" width="40" height="40" alt="IDEA"/>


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
"-Denvironment=${environment}"
"-Dbrowser=${browser}"
"-DbrowserVersion=${browser_version}"
"-DbrowserSize=${browser_size}"
"-Dheadless=${headless}"
"-DbaseUrl=${baseUrl}"

```

---

## Allure отчет

[Отчёт последней сборки в Jenkins](https://jenkins.qa.guru/job/44_Mashechka_Ch_ui_tests_Red_Soft_new/14/allure/)

### Основная страница отчёта

![Allure Overview](images/screen/AllureMain.png)


### Тест-кейсы 

![Allure Overview](images/screen/Tests.png)

### Графики


![Allure Graphs: Status, Severity](images/screen/Grafic1.png)
![Allure Graphs: Duration, Duration trend](images/screen/Grafic2.png)
![Allure Graphs: Retries trend, Categories trend](images/screen/Grafic3.png)


---

## Интеграция с Allure TestOps

---

[Запуск тестов в Allure TestOps](https://allure.qa.guru/project/5461)

### Allure TestOps Dashboard

![Allure TestOps Dashboard](images/screen/TestOps1.png)
![Allure TestOps Dashboard](images/screen/TestOps2.png)

---


## Интеграция с Jira

![Jira](images/screen/Jira.png)


---


## Уведомление в Telegram при помощи бота

---

![Telegram](images/screen/Telegram.png)

---

## Примеры видео выполнения тестов на Selenoid

---

![Selenoid Video](images/video/Video.gif)



