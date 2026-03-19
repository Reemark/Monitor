package com.example.model;

public record MatchRecord(
    String id,
    String winnerName,
    int score,
    String mode,
    int durationSeconds,
    String status,
    String serverIp
) {}