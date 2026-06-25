package com.oop.week_11;

import java.util.List;
import java.util.function.Predicate;

public interface Repository<T extends SoccerEntity> {
    void add(T item);
    List<T> getAll();
    T getById(String id);
    boolean update(T item);
    boolean remove(String id);
    List<T> filter(Predicate<T> predicate);
}