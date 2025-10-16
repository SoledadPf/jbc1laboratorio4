package edu.cibertec.jbc2laboratorio4.controller;

import edu.cibertec.jbc2laboratorio4.entity.UsuarioEntity;
import edu.cibertec.jbc2laboratorio4.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import javax.validation.Valid;

@Controller
public class UsuarioController {

    @RequestMapping("/")
    public String loginMostrar(UsuarioEntity usuario){
        return "login";
    }

    @Autowired
    private UsuarioService usuarioService;

    @RequestMapping("login")
    public ModelAndView login(UsuarioEntity usuario){
        ModelAndView mv = new ModelAndView("login");
        usuario = usuarioService.validarUsuario(usuario);
        if(usuario!=null){
            mv.setViewName("bienvenida");
            mv.addObject("usuario", usuario);
        }else{
            mv.addObject("msgError", "Usuario o contraseña incorrecto");
        }
        return mv;
    }

    @RequestMapping("mantenimientoUsuarios")
    public ModelAndView mantenimientoUsuarios() {
        ModelAndView mv = new ModelAndView("mantenimientoUsuarios");
        mv.addObject("listaPersonas", usuarioService.listarUsuarios());
        return mv;
    }

    @RequestMapping("formularioUsuario")
    public ModelAndView formularioUsuario() {
        ModelAndView mv = new ModelAndView();
        mv.addObject("usuarioBean", new UsuarioEntity());
        return mv;
    }

    @RequestMapping("registrarUsuario")
    public ModelAndView registrarUsuario(@RequestParam(value = "archivo",required = false) MultipartFile archivo,
                                         @Valid @ModelAttribute("usuarioBean") UsuarioEntity usuario, BindingResult resultadoValidado){
        ModelAndView mv = new ModelAndView("formularioUsuario");
        try {
            if(!archivo.isEmpty()){
                usuario.setFoto(archivo.getBytes());
            }
            if(resultadoValidado.hasErrors()){
                mv.addObject("usuarioBean", usuario);
                mv.addObject("msgError", "Los datos ingresados no son los correctos");
            }else{
                UsuarioEntity usuarioTemp = usuarioService.registrarUsuario(usuario);
                if(usuarioTemp!=null){
                    mv.setViewName("mantenimientoUsuarios");
                    mv.addObject("listaPersonas", usuarioService.listarUsuarios());
                }else{
                    mv.addObject("usuarioBean", usuarioTemp);
                    mv.addObject("msgError", "Ocurrio un error al momento de guardar");
                }
            }
        } catch (Exception ex) {
            mv.addObject("usuarioBean", usuario);
            mv.addObject("msgError", "Ocurrio un error en: "+ex.getMessage() );
        }
        return mv;
    }

    @RequestMapping("eliminarUsuario")
    public ModelAndView eliminarUsuario(Integer idUsuario){
        ModelAndView mv = new ModelAndView("mantenimientoUsuarios");
        try {
            usuarioService.eliminarUsuario(idUsuario);
            mv.addObject("listaPersonas", usuarioService.listarUsuarios());
            mv.addObject("msgExito", "Se elimino correctamente");
        } catch (Exception ex) {
            mv.addObject("listaPersonas", usuarioService.listarUsuarios());
            mv.addObject("msgError", "Ocurrio un error en: "+ex.getMessage());
        }
        return mv;
    }
}
