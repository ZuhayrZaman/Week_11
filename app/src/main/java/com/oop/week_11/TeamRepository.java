package com.oop.week_11;

import java.util.List;
import java.util.stream.Collectors;

public class TeamRepository extends BaseRepository<Team> {

    public CustomIterator<Team> getIterator() {
        return new TeamIterator(getAll());
    }

    public List<Team> filterByLeague(String league) {
        if (league == null || league.trim().isEmpty()) {
            throw new IllegalArgumentException("League cannot be null or empty");
        }

        return items.stream()
                .filter(team -> league.equalsIgnoreCase(team.getLeague()))
                .collect(Collectors.toList());
    }

    public List<Team> filterByCountry(String country) {
        if (country == null || country.trim().isEmpty()) {
            throw new IllegalArgumentException("Country cannot be null or empty");
        }

        return items.stream()
                .filter(team -> country.equalsIgnoreCase(team.getCountry()))
                .collect(Collectors.toList());
    }

    public List<Team> sortByFoundingYear(boolean ascending) {
        return items.stream()
                .sorted((t1, t2) -> ascending ?
                        Integer.compare(t1.getFoundingYear(), t2.getFoundingYear()) :
                        Integer.compare(t2.getFoundingYear(), t1.getFoundingYear()))
                .collect(Collectors.toList());
    }

    public List<Team> searchByName(String query) {
        if (query == null) {
            throw new IllegalArgumentException("Search query cannot be null");
        }

        String searchQuery = query.toLowerCase().trim();

        return items.stream()
                .filter(team -> team.getName().toLowerCase().contains(searchQuery))
                .collect(Collectors.toList());
    }
}
