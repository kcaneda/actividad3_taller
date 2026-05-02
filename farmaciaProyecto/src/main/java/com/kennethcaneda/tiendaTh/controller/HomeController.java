package com.kennethcaneda.tiendaTh.controller;

import com.kennethcaneda.tiendaTh.entity.Usuarios;
import com.kennethcaneda.tiendaTh.repository.UsuarioRepository;
import com.kennethcaneda.tiendaTh.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeController {
    private final AuthService authService;
    private final UsuarioRepository usuarioRepository;

    public HomeController(AuthService authService, UsuarioRepository usuarioRepository) {
        this.authService = authService;
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping("/login")
    public String login(){
        return "login";
    }

    @GetMapping("/home")
    public String home(){
        return "home";
    }

    @GetMapping("/")
    public String redirectHome(){
        return "redirect:/home";
    }

    @GetMapping("/register")
    public String register(){
        return "register";
    }

    @PostMapping("/register")
    public String registerForm(@ModelAttribute("usuario") @Valid Usuarios usuario, BindingResult bindingResult, Model model){
        if (bindingResult.hasErrors()){
            model.addAttribute("errores", bindingResult.getAllErrors());
            return "register";
        }

        boolean exito = authService.register(usuario.getUsername(), usuario.getEmail(), usuario.getPassword());
        if (!exito) {
            model.addAttribute("errorRegistro", "El email ya está en uso");
            return "register";
        }
        return "redirect:/login?registered";
    }

    @GetMapping("/error")
    public String error(){
        return "error";
    }

}


