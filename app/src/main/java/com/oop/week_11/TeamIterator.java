package com.oop.week_11;

import java.util.List;
import java.util.NoSuchElementException;

public class TeamIterator implements CustomIterator<Team> {
    private final List<Team> teams;
    private int position = 0;
    public TeamIterator(List<Team> teams) {
        this.teams = teams;
    }

    @Override
    public boolean hasNext() {
        return position < teams.size();
    }

    @Override
    public Team next() {
        if (!hasNext()) {
            throw new NoSuchElementException("No more teams to iterate");
        }
        return teams.get(position++);
    }

    public void reset() {
        position = 0;
    }
}