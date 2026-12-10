package ru.arc.service.core;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Точка запуска приложения {@code core-arc}.
 * <p>
 * Spring Boot создаёт контекст Spring Web MVC и запускает встроенный HTTP-сервер.
 * Поиск компонентов начинается с пакета {@code ru.arc.service.core}.
 */
@SpringBootApplication
public class CoreArcApplication {

    /**
     * Запускает сервис реестра поручений с настройками из окружения и аргументов командной строки.
     *
     * @param args аргументы командной строки, которые Spring Boot получает без изменений.
     */
    public static void main(final String[] args) {
        SpringApplication.run(CoreArcApplication.class, args);
    }
}
