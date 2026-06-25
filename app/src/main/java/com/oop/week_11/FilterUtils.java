package com.oop.week_11;

import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class FilterUtils {
    public static Predicate<Team> createTeamNamePredicate(String query) {
        if (query == null || query.trim().isEmpty()) {
            return team -> true; // Return all teams if query is empty
        }

        String searchQuery = query.toLowerCase().trim();
        return team -> team.getName().toLowerCase().contains(searchQuery);
    }

    public static Predicate<Team> createTeamLeaguePredicate(String league) {
        if (league == null || league.trim().isEmpty()) {
            return team -> true; // Return all teams if league is empty
        }

        String searchLeague = league.toLowerCase().trim();
        return team -> team.getLeague().toLowerCase().contains(searchLeague);
    }

    public static Predicate<Player> createPlayerNamePredicate(String query) {
        if (query == null || query.trim().isEmpty()) {
            return player -> true; // Return all players if query is empty
        }

        String searchQuery = query.toLowerCase().trim();
        return player -> player.getName().toLowerCase().contains(searchQuery);
    }

    public static Predicate<Player> createPlayerTeamPredicate(String team) {
        if (team == null || team.trim().isEmpty()) {
            return player -> true; // Return all players if team is empty
        }

        String searchTeam = team.toLowerCase().trim();
        return player -> player.getTeam().toLowerCase().contains(searchTeam);
    }

    public static Predicate<Match> createMatchTeamPredicate(String team) {
        if (team == null || team.trim().isEmpty()) {
            return match -> true; // Return all matches if team is empty
        }

        String searchTeam = team.toLowerCase().trim();
        return match ->
                match.getHomeTeam().toLowerCase().contains(searchTeam) ||
                        match.getAwayTeam().toLowerCase().contains(searchTeam);
    }

    public static Predicate<Match> createMatchCompetitionPredicate(String competition) {
        if (competition == null || competition.trim().isEmpty()) {
            return match -> true; // Return all matches if competition is empty
        }

        String searchCompetition = competition.toLowerCase().trim();
        return match -> match.getCompetition().toLowerCase().contains(searchCompetition);
    }

    public static <T> List<T> filterEntities(List<T> items, Predicate<T> predicate) {
        return items.stream()
                .filter(predicate)
                .collect(Collectors.toList());
    }
}