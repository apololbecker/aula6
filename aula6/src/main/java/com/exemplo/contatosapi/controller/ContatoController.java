package com.exemplo.contatosapi.controller;

import com.exemplo.contatosapi.model.Contato;
import com.exemplo.contatosapi.service.ContatoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contatos")
@Tag(name = "Contatos", description = "API para gerenciamento de contatos pessoais")
public class ContatoController {

    private final ContatoService service;

    public ContatoController(ContatoService service) {
        this.service = service;
    }

    // -------------------------------------------------------
    // GET /api/contatos → listar todos
    // -------------------------------------------------------
    @GetMapping
    @Operation(summary = "Listar todos os contatos", description = "Retorna a lista completa de contatos cadastrados")
    @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
    public ResponseEntity<List<Contato>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    // -------------------------------------------------------
    // GET /api/contatos/{id} → buscar por ID
    // -------------------------------------------------------
    @GetMapping("/{id}")
    @Operation(summary = "Buscar contato por ID", description = "Retorna um contato específico pelo seu ID")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Contato encontrado"),
        @ApiResponse(responseCode = "404", description = "Contato não encontrado")
    })
    public ResponseEntity<Contato> buscarPorId(
            @Parameter(description = "ID do contato", example = "1")
            @PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    // -------------------------------------------------------
    // GET /api/contatos/pesquisa?nome=... → pesquisar por nome
    // -------------------------------------------------------
    @GetMapping("/pesquisa")
    @Operation(summary = "Pesquisar contatos por nome", description = "Busca contatos cujo nome contenha o texto informado (sem diferenciar maiúsculas)")
    @ApiResponse(responseCode = "200", description = "Pesquisa realizada com sucesso")
    public ResponseEntity<List<Contato>> pesquisarPorNome(
            @Parameter(description = "Texto para pesquisar no nome", example = "João")
            @RequestParam String nome) {
        return ResponseEntity.ok(service.pesquisarPorNome(nome));
    }

    // -------------------------------------------------------
    // POST /api/contatos → criar
    // -------------------------------------------------------
    @PostMapping
    @Operation(summary = "Criar novo contato", description = "Cadastra um novo contato no sistema")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Contato criado com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
        @ApiResponse(responseCode = "409", description = "E-mail já cadastrado")
    })
    public ResponseEntity<Contato> criar(
            @Valid @RequestBody Contato contato) {
        Contato novo = service.criar(contato);
        return ResponseEntity.status(HttpStatus.CREATED).body(novo);
    }

    // -------------------------------------------------------
    // PUT /api/contatos/{id} → atualizar
    // -------------------------------------------------------
    @PutMapping("/{id}")
    @Operation(summary = "Atualizar contato", description = "Atualiza os dados de um contato existente")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Contato atualizado com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
        @ApiResponse(responseCode = "404", description = "Contato não encontrado"),
        @ApiResponse(responseCode = "409", description = "E-mail já em uso por outro contato")
    })
    public ResponseEntity<Contato> atualizar(
            @Parameter(description = "ID do contato a ser atualizado", example = "1")
            @PathVariable Long id,
            @Valid @RequestBody Contato contato) {
        return ResponseEntity.ok(service.atualizar(id, contato));
    }

    // -------------------------------------------------------
    // DELETE /api/contatos/{id} → deletar
    // -------------------------------------------------------
    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar contato", description = "Remove um contato do sistema pelo seu ID")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Contato deletado com sucesso"),
        @ApiResponse(responseCode = "404", description = "Contato não encontrado")
    })
    public ResponseEntity<Void> deletar(
            @Parameter(description = "ID do contato a ser deletado", example = "1")
            @PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
