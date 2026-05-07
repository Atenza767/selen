package ru.netology.selen;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

class CallbackTest {
    private WebDriver driver;
    @BeforeAll
    static void setUpAll() {
// автоматическая настройка хромдрайвера с помощью WebDriver Manager
        WebDriverManager.chromedriver().setup();

    }
    @BeforeEach
    void setUp() {
        ChromeOptions options = new ChromeOptions();
// опции для управления режимами работы с памятью, будут полезны при запуске тестов в CI
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--no-sandbox");
// опция для включения headless-режима, обязателен при запуске тестов в CI
        options.addArguments("--headless");
        driver = new ChromeDriver(options);

        driver.get("http://localhost:9999");
    }
    @AfterEach

    public void tearDown() {
        driver.quit();
        driver = null;
    }
    @Test

    public void shouldTestSomething() {
// TODO реализовать логику автотеста
    }
}