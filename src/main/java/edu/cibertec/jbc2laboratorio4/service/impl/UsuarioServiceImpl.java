package edu.cibertec.jbc2laboratorio4.service.impl;

import edu.cibertec.jbc2laboratorio4.entity.UsuarioEntity;
import edu.cibertec.jbc2laboratorio4.repository.UsuarioRepository;
import edu.cibertec.jbc2laboratorio4.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService{
    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public UsuarioEntity validarUsuario(UsuarioEntity usuario) {
        return usuarioRepository.validarUsuario(usuario);
    }

    @Override
    public List<UsuarioEntity> listarUsuarios() {
        return usuarioRepository.listarUsuarios();
    }

    @Override
    public UsuarioEntity obtenerUsuario(Integer idUsuario) {
        return usuarioRepository.obtenerUsuario(idUsuario);
    }

    @Override
    public UsuarioEntity registrarUsuario(UsuarioEntity usuario) {
        return usuarioRepository.registrarUsuario(usuario);
    }

    @Override
    public UsuarioEntity actualizarUsuario(UsuarioEntity usuario) {
        return usuarioRepository.actualizarUsuario(usuario);
    }

    @Override
    public void eliminarUsuario(Integer idUsuario) {
        usuarioRepository.eliminarUsuario(idUsuario);
    }
}
