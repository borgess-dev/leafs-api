package com.codice.leafs.modules.core.domain.repositories;

import java.util.List;
import java.util.Optional;

public interface GenericRepository<TEntity, Key> {

    TEntity save(TEntity object);

    List<TEntity> saveAll(List<TEntity> objects);

    List<TEntity> findAll();

    Optional<TEntity> findById(Key id);

}
