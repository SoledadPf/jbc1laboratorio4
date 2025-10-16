package edu.cibertec.jbc2laboratorio4.repository;

import java.util.List;

import edu.cibertec.jbc2laboratorio4.entity.UsuarioEntity;

public interface UsuarioRepository {
    public UsuarioEntity validarUsuario(UsuarioEntity usuario);
    public List<UsuarioEntity> listarUsuarios();
    public UsuarioEntity obtenerUsuario(Integer idUsuario);
    public UsuarioEntity registrarUsuario(UsuarioEntity usuario);
    public UsuarioEntity actualizarUsuario(UsuarioEntity usuario);
    public void eliminarUsuario(Integer idUsuario);
}
