package com.example.generator;

import java.util.UUID;

import com.example.model.MatchRecord;
import com.example.model.PlayerStats;

import net.datafaker.Faker;

public class GameDataGenerator {
    private final Faker faker = new Faker();

    public MatchRecord generateFakeMatch() {
        return new MatchRecord(
            UUID.randomUUID().toString(),
            faker.funnyName().name(),
            faker.number().numberBetween(10, 50),
            faker.options().option("RANKED", "UNRANKED", "BRAWL"),
            faker.number().numberBetween(300, 1800),
            "FINISHED",
            faker.internet().ipV4Address()
        );
    }

    public PlayerStats generateFakePlayerStats(String playerId) {
        return new PlayerStats(
            playerId,
            faker.funnyName().name(), 
            faker.number().randomDouble(2, 40, 70),
            faker.number().numberBetween(800, 3200),
            faker.number().numberBetween(100, 5000)
        );
    }
}