package com.oop.week_11;

import java.util.List;
import java.util.NoSuchElementException;

public class MatchIterator implements CustomIterator<Match> {
    private final List<Match> matches;
    private int position = 0;
    public MatchIterator(List<Match> matches) {
        this.matches = matches;
    }
    @Override
    public boolean hasNext() {
        return position < matches.size();
    }
    @Override
    public Match next() {
        if (!hasNext()) {
            throw new NoSuchElementException("No more matches to iterate");
        }
        return matches.get(position++);
    }
    public void reset() {
        position = 0;
    }
}