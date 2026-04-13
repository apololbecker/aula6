package com.exemplo.contatosapi.service;

import com.exemplo.contatosapi.exception.ContatoNaoEncontradoException;
import com.exemplo.contatosapi.model.Contato;
import com.exemplo.contatosapi.repository.ContatoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContatoService {

    // Injeção de dependência via construtor (boa prática)
    private final ContatoRepository repository;

    public ContatoService(ContatoRepository repository) {
        this.repository = repository;
    }

    // -------------------------------------------------------
    // Listar todos os contatos
    // -------------------------------------------------------
    public List<Contato> listarTodos() {
        return repository.findAll();
    }

    // -------------------------------------------------------
    // Buscar contato por ID
    // -------------------------------------------------------
    public Contato buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ContatoNaoEncontradoException(id));
    }

    // -------------------------------------------------------
    // Criar novo contato
    // -------------------------------------------------------
    public Contato criar(Contato contato) {
        // Verifica se já existe contato com o mesmo e-mail
        repository.findByEmail(contato.getEmail()).ifPresent(c -> {
            throw new IllegalArgumentException(
                    "Já existe um contato cadastrado com o e-mail: " + contato.getEmail()
            );
        });
        return repository.save(contato);
    }

    // -------------------------------------------------------
    // Atualizar contato existente
    // -------------------------------------------------------
    public Contato atualizar(Long id, Contato dadosNovos) {
        // Verifica se o contato existe
        Contato contatoExistente = buscarPorId(id);

        // Verifica se o novo e-mail já pertence a outro contato
        repository.findByEmail(dadosNovos.getEmail()).ifPresent(c -> {
            if (!c.getId().equals(id)) {
                throw new IllegalArgumentException(
                        "O e-mail " + dadosNovos.getEmail() + " já está em uso por outro contato."
                );
            }
        });

        // Atualiza apenas os campos permitidos
        contatoExistente.setNome(dadosNovos.getNome());
        contatoExistente.setEmail(dadosNovos.getEmail());
        contatoExistente.setTelefone(dadosNovos.getTelefone());

        return repository.save(contatoExistente);
    }

    // -------------------------------------------------------
    // Deletar contato
    // -------------------------------------------------------
    public void deletar(Long id) {
        // Garante que o contato existe antes de deletar
        buscarPorId(id);
        repository.deleteById(id);
    }

    // -------------------------------------------------------
    // Pesquisar por nome (contendo, ignorando case)
    // -------------------------------------------------------
    public List<Contato> pesquisarPorNome(String nome) {
        return repository.findByNomeContainingIgnoreCase(nome);
    }
}
