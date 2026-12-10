package br.edu.ifba.espacopsicologiaapi.service;

import br.edu.ifba.espacopsicologiaapi.entity.Usuario;
import br.edu.ifba.espacopsicologiaapi.infrastructure.exception.BusinessException;
import br.edu.ifba.espacopsicologiaapi.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class UsuarioService implements UsuarioIService {

    private final UsuarioRepository usuarioRepository;

    @Override
    public Page<Usuario> findAll(Pageable pageable) {
        log.info("Listando usuários paginados.");
        return usuarioRepository.findAll(pageable);
    }

    @Override
    public Usuario findById(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Usuário não encontrado com o ID: " + id));
    }

    @Override
    @Transactional
    public Usuario save(Usuario usuario) {
        if (usuario == null) {
            throw new BusinessException("Dados do usuário não podem ser nulos.");
        }
        if (usuario.getId() != null) {
            throw new BusinessException("Usuário já possui ID e não pode ser criado como novo.");
        }
        if (usuario.getStatus() == null || usuario.getStatus().isBlank()) {
            usuario.setStatus("Ativo");
        }
        log.info("Salvando novo usuário: {}", usuario.getEmail());
        return usuarioRepository.save(usuario);
    }

    @Override
    @Transactional
    public Usuario update(Usuario usuario) {
        if (usuario == null || usuario.getId() == null) {
            throw new BusinessException("ID do usuário é obrigatório para atualização.");
        }
        findById(usuario.getId());
        log.info("Atualizando usuário ID: {}", usuario.getId());
        return usuarioRepository.save(usuario);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Usuario existente = findById(id);
        log.info("Removendo usuário ID: {}", existente.getId());
        usuarioRepository.delete(existente);
    }
}