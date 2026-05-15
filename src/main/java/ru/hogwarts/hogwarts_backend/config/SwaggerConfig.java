package ru.hogwarts.hogwarts_backend.config; // Указывает адрес файла внутри проекта

import io.swagger.v3.oas.models.OpenAPI;      // Подключает главный класс библиотеки Swagger
import io.swagger.v3.oas.models.info.Info;    // Подключает класс для хранения метаданных API
import org.springframework.context.annotation.Bean;          // Аннотация Spring для регистрации объекта в контексте
import org.springframework.context.annotation.Configuration; // Аннотация Spring, помечающая класс как файл настроек

@Configuration // Этот класс содержит конфигурацию приложения
public class SwaggerConfig { // Объявление публичного класса

    @Bean // Поручает Spring вызвать метод, сохранить результат и сделать доступным везде
    public OpenAPI customOpenAPI() { // Метод возвращает настроенный объект Swagger
        return new OpenAPI() // Создаёт новый экземпляр конфигурации
                .info(new Info() // Инициализирует блок с информацией об API
                        .title("Hogwarts School API") // Заголовок, отображаемый на странице Swagger UI
                        .version("1.0") // Номер версии твоего API
                        .description("API для управления студентами и факультетами Хогвартса")); // Текстовое описание
    } // Закрывает тело метода
} // Закрывает тело класса