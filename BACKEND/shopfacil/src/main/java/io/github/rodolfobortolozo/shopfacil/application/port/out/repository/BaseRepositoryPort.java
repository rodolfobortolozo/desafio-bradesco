package io.github.rodolfobortolozo.shopfacil.application.port.out.repository;

import java.io.Serializable;
import java.util.List;

public interface BaseRepositoryPort<T> {

    T salvar(T t);
    T buscarPorId(Serializable id);
    List<T> listarTodos();
    T atualizar(Serializable id, T t);
    void deletarPorId(Serializable id);
}
