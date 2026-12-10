package br.edu.ifba.espacopsicologiaapi.service;

import br.edu.ifba.espacopsicologiaapi.entity.Usuario;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UsuarioIService {

    Page<Usuario> findAll(Pageable pageable);

    Usuario findById(Long id);

    Usuario save(Usuario usuario);

    Usuario update(Usuario usuario);

    void delete(Long id);
}