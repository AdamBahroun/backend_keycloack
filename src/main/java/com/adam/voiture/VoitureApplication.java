package com.adam.voiture;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;

import com.adam.voiture.entities.Marque;
import com.adam.voiture.entities.Voiture;

import jakarta.annotation.PostConstruct;

@SpringBootApplication
public class VoitureApplication {

    @Autowired
    private RepositoryRestConfiguration repositoryRestConfiguration;

    public static void main(String[] args) {
        SpringApplication.run(VoitureApplication.class, args);
    }

    @PostConstruct
    void init() {
        repositoryRestConfiguration.exposeIdsFor(Voiture.class, Marque.class);
    }
}
