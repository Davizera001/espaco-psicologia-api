package br.edu.ifba.espacopsicologiaapi.controller;

import br.edu.ifba.espacopsicologiaapi.dto.UsuarioGetResponseDto;
import br.edu.ifba.espacopsicologiaapi.dto.UsuarioPostRequestDto;
import br.edu.ifba.espacopsicologiaapi.dto.UsuarioPutRequestDto;
import br.edu.ifba.espacopsicologiaapi.entity.Usuario;
import br.edu.ifba.espacopsicologiaapi.infrastructure.mapper.ObjectMapperUtil;
import br.edu.ifba.espacopsicologiaapi.service.UsuarioIService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/usuarios")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioIService usuarioService;
    private final ObjectMapperUtil objectMapperUtil;

    @GetMapping(path = "/findall", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Page<UsuarioGetResponseDto>> findAll(Pageable pageable) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(this.usuarioService.findAll(pageable)
                        .map(c -> objectMapperUtil.map(c, UsuarioGetResponseDto.class)));
    }

    @GetMapping(path = "/findbyid/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> findById(@PathVariable("id") Long id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(objectMapperUtil.map(
                        this.usuarioService.findById(id),
                        UsuarioGetResponseDto.class));
    }

    @PostMapping(path = "/save",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> save(@RequestBody @Valid UsuarioPostRequestDto usuarioPostRequestDto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(objectMapperUtil.map(
                        usuarioService.save(objectMapperUtil.map(usuarioPostRequestDto, Usuario.class)),
                        UsuarioGetResponseDto.class));
    }

    @PutMapping(path = "/update",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> update(@RequestBody @Valid UsuarioPutRequestDto usuarioPutRequestDto) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(objectMapperUtil.map(
                        usuarioService.update(objectMapperUtil.map(usuarioPutRequestDto, Usuario.class)),
                        UsuarioGetResponseDto.class));
    }

    @DeleteMapping(path = "/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {
        usuarioService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}