package edu.cibertec.jbc2laboratorio4.controller;

import edu.cibertec.jbc2laboratorio4.entity.PersonaEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.ServletRequest;
import javax.servlet.http.HttpServletRequest;

@Controller
@Scope("usuario")
public class SaludoController {
    @RequestMapping("saludo")
    public String saludar(){
        return "Saludo";
    }

    @RequestMapping("saludoPersonalizado1")
    public String saludar(Model modelo){
        modelo.addAttribute("nombre", "Juan");
        return "Saludo";
    }

    @RequestMapping("saludoPersonalizado2")
    public String saludar(Model modelo,String nombre){
        modelo.addAttribute("nombre", nombre);
        return "Saludo";
    }

    @RequestMapping("saludoPersonalizado3")
    public String saludar(Model modelo,PersonaEntity persona){
        modelo.addAttribute("p", persona);
        return "Saludo";
    }

    @RequestMapping("saludoPersonalizado4")
    public ModelAndView saludar(PersonaEntity persona){
        ModelAndView mv = new ModelAndView();
        mv.setViewName("Saludo");
        mv.addObject("p", persona);
        return mv;
    }

    @RequestMapping("saludoPersonalizado5")
    public ModelAndView saludar(ServletRequest request){
        ModelAndView mv = new ModelAndView();
        mv.setViewName("Saludo");
        PersonaEntity persona = new PersonaEntity(request.getParameter("nombres"), request.getParameter("apellidos"), Integer.parseInt(request.getParameter("edad")));
        mv.addObject("p", persona);
        return mv;
    }

    @RequestMapping("saludoPersonalizado6")
    public ModelAndView saludar(HttpServletRequest request){
        ModelAndView mv = new ModelAndView();
        mv.setViewName("Saludo");
        PersonaEntity persona = new PersonaEntity(request.getParameter("nombres"), request.getParameter("apellidos"), Integer.parseInt(request.getParameter("edad")));
        mv.addObject("p", persona);
        return mv;
    }

    @Autowired
    @Qualifier("personaBase")
    private PersonaEntity personaBean;

    @RequestMapping("saludoPersonalizado7")
    public ModelAndView saludarConBean(){
        ModelAndView mv = new ModelAndView();
        mv.setViewName("Saludo");
        mv.addObject("p", personaBean);
        return mv;
    }
}
