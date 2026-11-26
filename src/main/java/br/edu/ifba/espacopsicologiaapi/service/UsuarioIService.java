package br.edu.ifba.espacopsicologiaapi.service;

import br.edu.ifba.espacopsicologiaapi.entity.Usuario;
import java.util.List;

public interface UsuarioIService {
    List<Usuario> findAll();
    Usuario findById(Long id);
    Usuario save(Usuario usuario);
    Usuario update(Usuario usuario);
    void delete(Long id);
}