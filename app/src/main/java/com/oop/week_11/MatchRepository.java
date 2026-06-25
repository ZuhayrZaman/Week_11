package com.oop.week_11;

import java.util.List;
import java.util.stream.Collectors;

public class MatchRepository extends BaseRepository<Match> {
    public CustomIterator<Match> getIterator() {
        return new MatchIterator(getAll());
    }
    public List<Match> filterByTeam(String team) {
        if (team == null || team.trim().isEmpty()) {
            throw new IllegalArgumentException("Team cannot be null or empty");
        }

        return items.stream()
                .filter(match -> team.equalsIgnoreCase(match.getHomeTeam()) ||
                        team.equalsIgnoreCase(match.getAwayTeam()))
                .collect(Collectors.toList());
    }

    public List<Match> filterByCompetition(String competition) {
        if (competition == null || competition.trim().isEmpty()) {
            throw new IllegalArgumentException("Competition cannot be null or empty");
        }

        return items.stream()
                .filter(match -> competition.equalsIgnoreCase(match.getCompetition()))
                .collect(Collectors.toList());
    }

    public List<Match> filterByVenue(String venue) {
        if (venue == null || venue.trim().isEmpty()) {
            throw new IllegalArgumentException("Venue cannot be null or empty");
        }

        return items.stream()
                .filter(match -> venue.equalsIgnoreCase(match.getVenue()))
                .collect(Collectors.toList());
    }

    public List<Match> sortByDate(boolean ascending) {
        // Using stream, lambda, and comparator to sort matches by date
        return items.stream()
                .sorted((m1, m2) -> ascending ?
                        m1.getDate().compareTo(m2.getDate()) :
                        m2.getDate().compareTo(m1.getDate()))
                .collect(Collectors.toList());
    }

    public List<Match> searchByTeamName(String query) {
        if (query == null) {
            throw new IllegalArgumentException("Search query cannot be null");
        }

        String searchQuery = query.toLowerCase().trim();

        return items.stream()
                .filter(match -> match.getHomeTeam().toLowerCase().contains(searchQuery) ||
                        match.getAwayTeam().toLowerCase().contains(searchQuery))
                .collect(Collectors.toList());
    }
}