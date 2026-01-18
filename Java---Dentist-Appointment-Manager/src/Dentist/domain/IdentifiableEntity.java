package domain;

public interface IdentifiableEntity<T> {
    T getID();
    void setID(T id);
}