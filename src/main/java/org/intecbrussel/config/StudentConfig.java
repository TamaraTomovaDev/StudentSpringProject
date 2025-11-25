package org.intecbrussel.config;

import org.intecbrussel.model.StudentModel;
import org.intecbrussel.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;

@Configuration // Spring gaat op zoek naar methodes met @Bean binnen deze klasse
public class StudentConfig {
    @Bean // Spring moet een object maken van deze methode. Dit object komt in de Spring Application Contex
    CommandLineRunner commandLineRunner(StudentRepository repository) {
        return args -> { // dit draait automatisch na application starup
            StudentModel mariam = new StudentModel(
                    "mariam",
                    "mariam@gmail.com",
                    LocalDate.of(2000, Month.JANUARY, 5)
            );
            StudentModel alex = new StudentModel(
                    "Alex",
                    "alex2gmail.com",
                    LocalDate.of(2000, Month.JANUARY, 5)
            );
            StudentModel john = new StudentModel(
                    "john",
                    "john@gmail.com",
                    LocalDate.of(2000, Month.JANUARY, 5)
            );
            StudentModel tony = new StudentModel(
                    "tony",
                    "tony@gmail.com",
                    LocalDate.of(2000, Month.JANUARY, 5)
            );
            StudentModel jane = new StudentModel(
                    "jane",
                    "jane@gmail.com",
                    LocalDate.of(2000, Month.JANUARY, 5)
            );
            StudentModel jack = new StudentModel(
                    "jack",
                    "jack@gmail.com",
                    LocalDate.of(2000, Month.JANUARY, 5)
            );
            repository.saveAll(List.of(mariam, alex, john, tony, jack));
        };
    }
}
