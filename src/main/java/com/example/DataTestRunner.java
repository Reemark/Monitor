package com.example;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.entity.Profil;
import com.example.service.ProfilService;

@Configuration
public class DataTestRunner {

    @Bean
    CommandLineRunner testProfil(ProfilService profilService) {
        return args -> {
            com.example.dto.ProfilDto pDto = new com.example.dto.ProfilDto();
            pDto.setName("Test CommandLine");

            // On SAUVEGARDE le profil pour générer l'ID
            pDto = profilService.saveProfil(pDto);

            System.out.println("✅ Profil de test créé avec ID : " + pDto.getId());
        };
    }
}
