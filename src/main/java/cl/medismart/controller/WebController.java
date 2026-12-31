package cl.medismart.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.stereotype.Controller;

@Controller
public class WebController {

    // Debe coincidir con el 'action' del formulario
    @GetMapping("/disp") 
    public String cambiarPantalla() {
        // Asume que tienes disp.html en src/main/resources/templates/
    	System.out.println("################## cambiarPantalla----------------> ");
    	return "disp";
    }
}