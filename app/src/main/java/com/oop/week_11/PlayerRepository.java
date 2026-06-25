package com.oop.week_11;

import java.util.List;
import java.util.stream.Collectors;

public class PlayerRepository extends BaseRepository<Player> {

    public CustomIterator<Player> getIterator() {
        return new PlayerIterator(getAll());
    }

    public List<Player> filterByTeam(String team) {
        if (team == null || team.trim().isEmpty()) {
            throw new IllegalArgumentException("Team cannot be null or empty");
        }

        return items.stream()
                .filter(player -> team.equalsIgnoreCase(player.getTeam()))
                .collect(Collectors.toList());
    }

    public List<Player> filterByPosition(String position) {
        if (position == null || position.trim().isEmpty()) {
            throw new IllegalArgumentException("Position cannot be null or empty");
        }

        return items.stream()
                .filter(player -> position.equalsIgnoreCase(player.getPosition()))
                .collect(Collectors.toList());
    }
    public List<Player> filterByNationality(String nationality) {
        if (nationality == null || nationality.trim().isEmpty()) {
            throw new IllegalArgumentException("Nationality cannot be null or empty");
        }

        return items.stream()
                .filter(player -> nationality.equalsIgnoreCase(player.getNationality()))
                .collect(Collectors.toList());
    }

    public List<Player> sortByAge(boolean ascending) {
        return items.stream()
                .sorted((p1, p2) -> ascending ?
                        Integer.compare(p1.getAge(), p2.getAge()) :
                        Integer.compare(p2.getAge(), p1.getAge()))
                .collect(Collectors.toList());
    }

    public List<Player> searchByName(String query) {
        if (query == null) {
            throw new IllegalArgumentException("Search query cannot be null");
        }

        String searchQuery = query.toLowerCase().trim();

        return items.stream()
                .filter(player -> player.getName().toLowerCase().contains(searchQuery))
                .collect(Collectors.toList());
    }
}