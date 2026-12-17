package org.example.repositories;

import java.util.List;

public interface Repository<T> {

    void guardar(T entidad);

    List<T> listarTodos();
}
