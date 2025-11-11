package io.github.rodolfobortolozo.shopfacil.infrastructure.adapter.out.jpa;

import io.github.rodolfobortolozo.shopfacil.domain.exception.BusinessException;
import io.github.rodolfobortolozo.shopfacil.infrastructure.adapter.out.jpa.Entity.BaseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import java.io.Serializable;
import java.util.List;

@NoRepositoryBean
public interface BaseJpaRepository<T extends BaseEntity> extends JpaRepository<T, Serializable> {

    static final String ID_NAO_ENCONTRADO = "ID não Localizado";
    static Runnable exIdNaoEncontrato = () -> { throw new BusinessException(ID_NAO_ENCONTRADO); };

    default T salvar(T t){
        return save(t);
    }

    default  T atualizar(Serializable id, T t){
        findById(id).ifPresentOrElse(
                res -> {
                    save(t);
                },
                exIdNaoEncontrato
        );

        return t;
    }

    default void deletarPorId(Serializable id){
        findById(id).ifPresentOrElse(
                res-> delete(res),
                exIdNaoEncontrato
        );
    }

    default List<T> buscarTodos() {
        return findAll();
    }

    default T buscarPorId(Serializable id){
        return findById(id)
                .orElseThrow(() -> {
                    throw new BusinessException(ID_NAO_ENCONTRADO);
                } );
    }


}
