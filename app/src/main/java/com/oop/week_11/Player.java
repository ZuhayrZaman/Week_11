
package com.oop.week_11;

import java.util.UUID;

public class Player implements SoccerEntity {
    private final String id;
    private String name;
    private int age;
    private String nationality;
    private String position;
    private String team;
    private int jerseyNumber;

    public Player(String name, int age, String nationality, String position, String team, int jerseyNumber) {
        this.id = UUID.randomUUID().toString();

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Player name cannot be null or empty");
        }
        this.name = name;

        if (age <= 0) {
            throw new IllegalArgumentException("Age must be positive");
        }
        this.age = age;

        if (nationality == null || nationality.trim().isEmpty()) {
            throw new IllegalArgumentException("Nationality cannot be null or empty");
        }
        this.nationality = nationality;

        if (position == null || position.trim().isEmpty()) {
            throw new IllegalArgumentException("Position cannot be null or empty");
        }
        this.position = position;

        if (team == null || team.trim().isEmpty()) {
            throw new IllegalArgumentException("Team cannot be null or empty");
        }
        this.team = team;

        if (jerseyNumber <= 0) {
            throw new IllegalArgumentException("Jersey number must be positive");
        }
        this.jerseyNumber = jerseyNumber;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getNationality() {
        return nationality;
    }

    public String getPosition() {
        return position;
    }

    public String getTeam() {
        return team;
    }

    public int getJerseyNumber() {
        return jerseyNumber;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Player name cannot be null or empty");
        }
        this.name = name;
    }

    public void setAge(int age) {
        if (age <= 0) {
            throw new IllegalArgumentException("Age must be positive");
        }
        this.age = age;
    }

    public void setNationality(String nationality) {
        if (nationality == null || nationality.trim().isEmpty()) {
            throw new IllegalArgumentException("Nationality cannot be null or empty");
        }
        this.nationality = nationality;
    }

    public void setPosition(String position) {
        if (position == null || position.trim().isEmpty()) {
            throw new IllegalArgumentException("Position cannot be null or empty");
        }
        this.position = position;
    }

    public void setTeam(String team) {
        if (team == null || team.trim().isEmpty()) {
            throw new IllegalArgumentException("Team cannot be null or empty");
        }
        this.team = team;
    }

    public void setJerseyNumber(int jerseyNumber) {
        if (jerseyNumber <= 0) {
            throw new IllegalArgumentException("Jersey number must be positive");
        }
        this.jerseyNumber = jerseyNumber;
    }

    @Override
    public String toString() {
        return "Player{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", nationality='" + nationality + '\'' +
                ", position='" + position + '\'' +
                ", team='" + team + '\'' +
                ", jerseyNumber=" + jerseyNumber +
                '}';
    }
}