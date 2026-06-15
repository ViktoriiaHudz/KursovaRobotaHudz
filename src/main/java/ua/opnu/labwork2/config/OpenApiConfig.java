package ua.opnu.labwork2.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Система управління проєктами та задачами")
                        .version("1.0.0")
                        .description("""
                                Backend-сервіс для управління проєктами,
                                задачами, користувачами, коментарями та тегами.

                                Система дозволяє:
                                - створювати та редагувати проєкти;
                                - керувати задачами;
                                - призначати виконавців;
                                - додавати коментарі;
                                - працювати з тегами;
                                - виконувати аналітичні запити.

                                Технології:
                                Spring Boot,
                                Spring Validation,
                                OpenAPI (Swagger).
                                """)
                        .contact(new Contact()
                                .name("Кафедра інформаційних технологій")
                                .email("it@op.edu.ua")));
    }
}