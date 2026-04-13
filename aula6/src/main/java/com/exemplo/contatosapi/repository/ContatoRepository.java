package com.exemplo.contatosapi.repository;

import com.exemplo.contatosapi.model.Contato;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ContatoRepository extends JpaRepository<Contato, Long> {

    /**
     * Query derivada 1: busca contatos cujo nome contenha o texto informado,
     * ignorando maiúsculas/minúsculas.
     * Equivale ao SQL: WHERE LOWER(nome) LIKE LOWER('%nome%')
     */
    List<Contato> findByNomeContainingIgnoreCase(String nome);

    /**
     * Query derivada 2: busca um contato pelo e-mail exato.
     * Equivale ao SQL: WHERE email = ?
     */
    Optional<Contato> findByEmail(String email);
}
