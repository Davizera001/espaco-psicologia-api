package br.edu.ifba.espacopsicologiaapi.service;

import br.edu.ifba.espacopsicologiaapi.entity.Usuario;
import br.edu.ifba.espacopsicologiaapi.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Camada de serviço contendo as regras de negócio para gerenciamento de usuários.
 */
@Service
@RequiredArgsConstructor
public class UsuarioService implements UsuarioIService {

    private final UsuarioRepository usuarioRepository;
    private static final Logger log = LoggerFactory.getLogger(UsuarioService.class);

    @Override
    public List<Usuario> findAll() {
        log.info("Listando todos os usuários cadastrados.");
        return usuarioRepository.findAll();
    }

    @Override
    public Usuario findById(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com ID: " + id));
    }

    @Override
    public Usuario save(Usuario usuario) {
        if (usuario == null) {
            throw new RuntimeException("Dados do usuário não preenchidos.");
        }
        if (usuario.getId() != null) {
            throw new RuntimeException("Usuário já existente no banco de dados.");
        }
        if (usuario.getStatus() == null || usuario.getStatus().isBlank()) {
            usuario.setStatus("Ativo");
        }
        log.info("Salvando novo usuário: {}", usuario.getEmail());
        return usuarioRepository.save(usuario);
    }

    @Override
    public Usuario update(Usuario usuario) {
        if (usuario == null || usuario.getId() == null) {
            throw new RuntimeException("ID do usuário é obrigatório para atualização.");
        }
        findById(usuario.getId()); // Garante que o registro existe antes de atualizar
        log.info("Atualizando usuário ID: {}", usuario.getId());
        return usuarioRepository.save(usuario);
    }

    @Override
    public void delete(Long id) {
        Usuario existente = findById(id);
        log.info("Excluindo usuário ID: {}", id);
        usuarioRepository.delete(existente);
    }
}