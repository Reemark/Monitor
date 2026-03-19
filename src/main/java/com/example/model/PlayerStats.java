package com.example.model;

public record PlayerStats(
    String playerId,
    String username,
    double winRate,
    int mmr,
    int playTimeHours
) {}
