package com.oop.week_11;

import java.util.UUID;

public class Match implements SoccerEntity {
    private final String id;
    private String homeTeam;
    private String awayTeam;
    private String score;
    private String competition;
    private String date;
    private String venue;

    public Match(String homeTeam, String awayTeam, String score, String competition, String date, String venue) {
        this.id = UUID.randomUUID().toString();

        if (homeTeam == null || homeTeam.trim().isEmpty()) {
            throw new IllegalArgumentException("Home team cannot be null or empty");
        }
        this.homeTeam = homeTeam;

        if (awayTeam == null || awayTeam.trim().isEmpty()) {
            throw new IllegalArgumentException("Away team cannot be null or empty");
        }
        this.awayTeam = awayTeam;

        if (score == null || score.trim().isEmpty()) {
            throw new IllegalArgumentException("Score cannot be null or empty");
        }
        this.score = score;

        if (competition == null || competition.trim().isEmpty()) {
            throw new IllegalArgumentException("Competition cannot be null or empty");
        }
        this.competition = competition;

        if (date == null || date.trim().isEmpty()) {
            throw new IllegalArgumentException("Date cannot be null or empty");
        }
        this.date = date;

        if (venue == null || venue.trim().isEmpty()) {
            throw new IllegalArgumentException("Venue cannot be null or empty");
        }
        this.venue = venue;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getName() {
        return homeTeam + " vs " + awayTeam;
    }

    public String getHomeTeam() {
        return homeTeam;
    }

    public String getAwayTeam() {
        return awayTeam;
    }

    public String getScore() {
        return score;
    }

    public String getCompetition() {
        return competition;
    }

    public String getDate() {
        return date;
    }

    public String getVenue() {
        return venue;
    }

    public void setHomeTeam(String homeTeam) {
        if (homeTeam == null || homeTeam.trim().isEmpty()) {
            throw new IllegalArgumentException("Home team cannot be null or empty");
        }
        this.homeTeam = homeTeam;
    }

    public void setAwayTeam(String awayTeam) {
        if (awayTeam == null || awayTeam.trim().isEmpty()) {
            throw new IllegalArgumentException("Away team cannot be null or empty");
        }
        this.awayTeam = awayTeam;
    }

    public void setScore(String score) {
        if (score == null || score.trim().isEmpty()) {
            throw new IllegalArgumentException("Score cannot be null or empty");
        }
        this.score = score;
    }

    public void setCompetition(String competition) {
        if (competition == null || competition.trim().isEmpty()) {
            throw new IllegalArgumentException("Competition cannot be null or empty");
        }
        this.competition = competition;
    }

    public void setDate(String date) {
        if (date == null || date.trim().isEmpty()) {
            throw new IllegalArgumentException("Date cannot be null or empty");
        }
        this.date = date;
    }

    public void setVenue(String venue) {
        if (venue == null || venue.trim().isEmpty()) {
            throw new IllegalArgumentException("Venue cannot be null or empty");
        }
        this.venue = venue;
    }

    @Override
    public String toString() {
        return "Match{" +
                "id='" + id + '\'' +
                ", homeTeam='" + homeTeam + '\'' +
                ", awayTeam='" + awayTeam + '\'' +
                ", score='" + score + '\'' +
                ", competition='" + competition + '\'' +
                ", date='" + date + '\'' +
                ", venue='" + venue + '\'' +
                '}';
    }
}