package com.example.controller;

import java.util.List;
import java.util.stream.Stream;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.generator.GameDataGenerator;
import com.example.model.MatchRecord;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.DistributionSummary;
import io.micrometer.core.instrument.MeterRegistry;

@RestController
@RequestMapping("/api/matches")
public class MatchController {

    private final GameDataGenerator generator = new GameDataGenerator();
    private final MeterRegistry meterRegistry;

    // Compteur total de matches générés
    private final Counter matchesGeneratedCounter;

    public MatchController(MeterRegistry meterRegistry) {
        this.meterRegistry = meterRegistry;
        this.matchesGeneratedCounter = Counter.builder("matches_generated_total")
            .description("Nombre total de matches générés")
            .register(meterRegistry);
    }

    @GetMapping
    public List<MatchRecord> getAllMatches() {
        List<MatchRecord> matches = Stream.generate(generator::generateFakeMatch)
                     .limit(10)
                     .toList();

        for (MatchRecord match : matches) {
            // Incrémenter le compteur total
            matchesGeneratedCounter.increment();

            // Compteur par mode de jeu
            Counter.builder("matches_by_mode_total")
                .description("Nombre de matches par mode de jeu")
                .tag("mode", match.mode())
                .register(meterRegistry)
                .increment();

            // Distribution de la durée des matches
            DistributionSummary.builder("match_duration_seconds")
                .description("Durée des matches en secondes")
                .register(meterRegistry)
                .record(match.durationSeconds());

            // Distribution des scores
            DistributionSummary.builder("match_score")
                .description("Distribution des scores des matches")
                .register(meterRegistry)
                .record(match.score());
        }

        return matches;
    }
}