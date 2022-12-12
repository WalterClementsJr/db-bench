package io.walterjr.dao;


import java.util.List;

public interface Dao<T, K> {
    boolean save(T t);

    boolean saveAll(List<T> entities);

    boolean update(K id, T t);

    boolean delete(K id);

    List<T> findAll();

    T findById(K id);
}