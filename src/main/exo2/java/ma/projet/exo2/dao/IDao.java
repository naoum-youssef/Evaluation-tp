package ma.projet.exo2.dao;

import java.util.List;

public interface IDao<T> {
    T save(T t);
    T update(T t);
    void delete(T t);
    T findById(int id);
    List<T> findAll();
}
