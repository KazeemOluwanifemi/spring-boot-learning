package com.amigoscode.student;


import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;

@Configuration
public class StudentConfig {

    @Bean
    CommandLineRunner commandLineRunner(StudentRepository repository){
        return args -> {
            Student tobi =
                    new Student(
                            "Tobi",
                            "tomi.2200410@gmail.com",
                            LocalDate.of(2003, Month.JANUARY, 22));

            Student alex =
                    new Student(
                            "Alex",
                            "tomi.2200410@gmail.com",
                            LocalDate.of(1990, Month.MAY, 10));

            repository.saveAll(
                    List.of(tobi, alex));
        };
    }
}
