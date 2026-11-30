package br.edu.ifba.espacopsicologiaapi.controller;

import br.edu.ifba.espacopsicologiaapi.entity.Usuario;
import br.edu.ifba.espacopsicologiaapi.service.UsuarioIService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller REST responsável por expor os endpoints da entidade Usuario.
 */
@RestController
@RequestMapping(path = "/usuarios")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioIService usuarioService;

    /**
     * Lista todos os usuários cadastrados na base de dados.
     * Rota: GET http://localhost:8080/usuarios/findall
     */
    @GetMapping(path = "/findall", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> findAll() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(usuarioService.findAll());
    }

    /**
     * Busca um usuário específico pelo ID.
     * Rota: GET http://localhost:8080/usuarios/findbyid/{id}
     */
    @GetMapping(path = "/findbyid/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> findById(@PathVariable("id") Long id) {
        try {
            return ResponseEntity.status(HttpStatus.OK)
                    .body(usuarioService.findById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }

    /**
     * Cadastra um novo usuário.
     * Rota: POST http://localhost:8080/usuarios/save
     */
    @PostMapping(path = "/save",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> save(@RequestBody Usuario usuario) {
        try {
            Usuario salvo = usuarioService.save(usuario);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(salvo);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }

    /**
     * Atualiza os dados de um usuário existente.
     * Rota: PUT http://localhost:8080/usuarios/update
     */
    @PutMapping(path = "/update",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> update(@RequestBody Usuario usuario) {
        try {
            Usuario atualizado = usuarioService.update(usuario);
            return ResponseEntity.status(HttpStatus.OK)
                    .body(atualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }

    /**
     * Remove um usuário pelo ID.
     * Rota: DELETE http://localhost:8080/usuarios/delete/{id}
     */
    @DeleteMapping(path = "/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {
        try {
            usuarioService.delete(id);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }
}