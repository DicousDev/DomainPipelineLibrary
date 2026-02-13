package io.github.dicousdev;

public interface DomainFactory<T> {

    void execute(Object state, T target);
}
