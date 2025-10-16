package edu.cibertec.jbc2laboratorio4.config;

import edu.cibertec.jbc2laboratorio4.entity.PersonaEntity;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationContext {
    @Bean
    public PersonaEntity personaBase(){
        return new PersonaEntity("JUAN CARLOS", "PEREZ GIL", 30);
    }
}
