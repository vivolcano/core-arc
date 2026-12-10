package ru.arc.bff.core;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.web.server.reactive.context.ReactiveWebServerApplicationContext;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.boot.test.context.SpringBootTest.UseMainMethod.ALWAYS;
import static org.springframework.boot.test.context.SpringBootTest.WebEnvironment.RANDOM_PORT;

/**
 * Проверяет запуск через {@link CoreBffArcApplication#main(String[])}.
 * <p>
 * Случайный порт позволяет выполнить проверку рядом с уже запущенным приложением.
 */
@SpringBootTest(webEnvironment = RANDOM_PORT, useMainMethod = ALWAYS)
@DisplayName("Запуск core-bff-arc")
class CoreBffArcApplicationTest {

    /**
     * Проверяет, что Spring выбрал контекст Spring WebFlux и сервер получил порт.
     *
     * @param context контекст приложения, созданный при запуске теста.
     */
    @Test
    @DisplayName("Spring WebFlux запускает HTTP-сервер на свободном порту")
    void shouldStartReactiveServer(@Autowired final ReactiveWebServerApplicationContext context) {
        final int port = context.getWebServer().getPort();

        assertThat(port).isPositive();
    }
}
