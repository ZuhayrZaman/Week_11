package com.oop.week_11;

import java.util.List;
import java.util.NoSuchElementException;

public class PlayerIterator implements CustomIterator<Player> {
    private final List<Player> players;
    private int position = 0;

    public PlayerIterator(List<Player> players) {
        this.players = players;
    }

    @Override
    public boolean hasNext() {
        return position < players.size();
    }

    @Override
    public Player next() {
        if (!hasNext()) {
            throw new NoSuchElementException("No more players to iterate");
        }
        return players.get(position++);
    }

    public void reset() {
        position = 0;
    }
}