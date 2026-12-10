package ru.arc.service.core;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.web.server.servlet.context.ServletWebServerApplicationContext;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.boot.test.context.SpringBootTest.UseMainMethod.ALWAYS;
import static org.springframework.boot.test.context.SpringBootTest.WebEnvironment.RANDOM_PORT;

/**
 * Проверяет запуск через {@link CoreArcApplication#main(String[])}.
 * <p>
 * Случайный порт позволяет выполнить проверку рядом с уже запущенным приложением.
 */
@SpringBootTest(webEnvironment = RANDOM_PORT, useMainMethod = ALWAYS)
@DisplayName("Запуск core-arc")
class CoreArcApplicationTest {

    /**
     * Проверяет, что Spring выбрал контекст Spring Web MVC и сервер получил порт.
     *
     * @param context контекст приложения, созданный при запуске теста.
     */
    @Test
    @DisplayName("Spring Web MVC запускает HTTP-сервер на свободном порту")
    void shouldStartServletServer(@Autowired final ServletWebServerApplicationContext context) {
        final int port = context.getWebServer().getPort();

        assertThat(port).isPositive();
    }
}
