package com.oop.week_11;

import java.util.UUID;

public class Team implements SoccerEntity {
    private final String id;
    private String name;
    private String country;
    private String league;
    private String stadium;
    private int foundingYear;

    public Team(String name, String country, String league, String stadium, int foundingYear) {
        this.id = UUID.randomUUID().toString();

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Team name cannot be null or empty");
        }
        this.name = name;

        if (country == null || country.trim().isEmpty()) {
            throw new IllegalArgumentException("Country cannot be null or empty");
        }
        this.country = country;

        if (league == null || league.trim().isEmpty()) {
            throw new IllegalArgumentException("League cannot be null or empty");
        }
        this.league = league;

        if (stadium == null || stadium.trim().isEmpty()) {
            throw new IllegalArgumentException("Stadium cannot be null or empty");
        }
        this.stadium = stadium;

        if (foundingYear <= 0) {
            throw new IllegalArgumentException("Founding year must be positive");
        }
        this.foundingYear = foundingYear;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public String getLeague() {
        return league;
    }

    public String getStadium() {
        return stadium;
    }

    public int getFoundingYear() {
        return foundingYear;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Team name cannot be null or empty");
        }
        this.name = name;
    }

    public void setCountry(String country) {
        if (country == null || country.trim().isEmpty()) {
            throw new IllegalArgumentException("Country cannot be null or empty");
        }
        this.country = country;
    }

    public void setLeague(String league) {
        if (league == null || league.trim().isEmpty()) {
            throw new IllegalArgumentException("League cannot be null or empty");
        }
        this.league = league;
    }

    public void setStadium(String stadium) {
        if (stadium == null || stadium.trim().isEmpty()) {
            throw new IllegalArgumentException("Stadium cannot be null or empty");
        }
        this.stadium = stadium;
    }

    public void setFoundingYear(int foundingYear) {
        if (foundingYear <= 0) {
            throw new IllegalArgumentException("Founding year must be positive");
        }
        this.foundingYear = foundingYear;
    }

    @Override
    public String toString() {
        return "Team{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", country='" + country + '\'' +
                ", league='" + league + '\'' +
                ", stadium='" + stadium + '\'' +
                ", foundingYear=" + foundingYear +
                '}';
    }
}