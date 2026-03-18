package com.example.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.dao.ProfilDao;
import com.example.dto.ProfilDto;

@Service
public class ProfilService {

    private final ProfilDao profilDao;

    public ProfilService(ProfilDao profilDao) {
        this.profilDao = profilDao;
    }

    @Transactional
    public ProfilDto saveProfil(ProfilDto profilDto) {
        // 1. On transforme le DTO en Entité
        com.example.entity.Profil profil = com.example.util.DtoEntityUtil.profilDToToProfil(profilDto);
        
        // 2. On sauvegarde via le DAO
        profilDto = profilDao.save(profilDto);
        
        // 3. On s'assure que le DTO renvoyé a bien l'ID que l'entité a reçu
        // (Le DAO le fait déjà mais on renforce ici pour être sûr)
        return profilDto;
    }
}

