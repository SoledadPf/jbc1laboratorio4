package edu.cibertec.jbc2laboratorio4.service;

import edu.cibertec.jbc2laboratorio4.entity.UsuarioEntity;

import java.util.List;

public interface UsuarioService {
    public UsuarioEntity validarUsuario(UsuarioEntity usuario);
    public List<UsuarioEntity> listarUsuarios();
    public UsuarioEntity obtenerUsuario(Integer idUsuario);
    public UsuarioEntity registrarUsuario(UsuarioEntity usuario);
    public UsuarioEntity actualizarUsuario(UsuarioEntity usuario);
    public void eliminarUsuario(Integer idUsuario);
}
