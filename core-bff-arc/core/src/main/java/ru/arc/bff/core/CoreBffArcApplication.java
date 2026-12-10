package ru.arc.bff.core;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Точка запуска приложения {@code core-bff-arc}.
 * <p>
 * Spring Boot создаёт контекст Spring WebFlux и запускает встроенный HTTP-сервер.
 * Поиск компонентов начинается с пакета {@code ru.arc.bff.core}.
 */
@SpringBootApplication
public class CoreBffArcApplication {

    /**
     * Запускает BFF реестра поручений с настройками из окружения и аргументов командной строки.
     *
     * @param args аргументы командной строки, которые Spring Boot получает без изменений.
     */
    public static void main(final String[] args) {
        SpringApplication.run(CoreBffArcApplication.class, args);
    }
}
