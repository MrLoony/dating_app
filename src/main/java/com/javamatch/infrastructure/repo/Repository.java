package com.javamatch.infrastructure.repo;

import java.util.List;
import java.util.Optional;

public interface Repository<ID, T> {

    Optional<T> findById(ID id);

    List<T> findAll();

    void save(T entity);
}
