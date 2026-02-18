package com.javamatch.domain.service;

import com.javamatch.domain.model.User;

public record MatchResult(User user, int score) {
}
