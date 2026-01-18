package repository;

import domain.IdentifiableEntity;

import java.util.Collection;

public interface IRepository<T extends IdentifiableEntity<id>,id> {
    T add(T entity);
    boolean delete(int id);
    void update(T entity);
    Collection<T> getAll();
    T getById(int id);
    int getSize();

}
