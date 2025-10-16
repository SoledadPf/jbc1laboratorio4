package edu.cibertec.jbc2laboratorio4.repository.impl;

import edu.cibertec.jbc2laboratorio4.entity.UsuarioEntity;
import edu.cibertec.jbc2laboratorio4.repository.UsuarioRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UsuarioRepositoryImpl implements UsuarioRepository{
    private List<UsuarioEntity>listaPersonas;
    public UsuarioRepositoryImpl() {
        listaPersonas = new ArrayList<>();
        listaPersonas.add(new UsuarioEntity(1,"jperezgil", "123456","JUAN CARLOS PEREZ GIL",null,null));
        listaPersonas.add(new UsuarioEntity(2,"mcabrera", "123456","MARLY CABRRERA AVELLANEDA",null,null));
        listaPersonas.add(new UsuarioEntity(3,"pbecerra", "123456","PEDRO BECERRA PEREZ",null,null));
    }

    @Override
    public UsuarioEntity validarUsuario(UsuarioEntity usuario) {
        return listaPersonas.stream().filter(p->p.getUser().equals(usuario.getUser())&&p.getPassword().equals(usuario.getPassword()))
                .findFirst().orElse(null);
    }

    @Override
    public List<UsuarioEntity> listarUsuarios() {
        return listaPersonas;
    }

    @Override
    public UsuarioEntity obtenerUsuario(Integer idUsuario) {
        return listaPersonas.stream().filter(p->p.getIdUsuario().equals(idUsuario))
                .findFirst().orElse(null);
    }

    @Override
    public UsuarioEntity registrarUsuario(UsuarioEntity usuario) {
        usuario.setIdUsuario(listaPersonas.size()+1);
        listaPersonas.add(usuario);
        return usuario;
    }

    @Override
    public UsuarioEntity actualizarUsuario(UsuarioEntity usuario) {
        listaPersonas.stream().forEach(p->{
            if(p.getIdUsuario().equals(usuario.getIdUsuario())){
                p.setUser(usuario.getUser());
                p.setPassword(usuario.getPassword());
                p.setNombreCompleto(usuario.getNombreCompleto());
                p.setFoto(usuario.getFoto());
            }
        });
        return usuario;
    }

    @Override
    public void eliminarUsuario(Integer idUsuario) {
        List<UsuarioEntity> listaPersonasTemp=new ArrayList<>();
        listaPersonas.stream().forEach(p->{
            if(!p.getIdUsuario().equals(idUsuario)){
                listaPersonasTemp.add(p);
            }
        });
        listaPersonas=listaPersonasTemp;
    }
}