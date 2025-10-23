package com.example.app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.app.model.FormInfo;

@Controller
@Scope("session")
public class MasterMindController {

    @Autowired
    public MasterMindService masterMindService;

    @GetMapping("/")
    public String showHome(Model model) {
        model.addAttribute("formInfo", new FormInfo()); // Crear formulario
        return "indexView";
    }

    @PostMapping("/")
    public String iniciarJuego(FormInfo formInfo) { //Inicializacion del juego
        masterMindService.nuevoJuego(formInfo.getMaxIntentos(), formInfo.getNumDigitos());
        return "redirect:/juego";
    }

    @GetMapping("/juego")
    public String showGame(Model model) {
        model.addAttribute("formInfo", new FormInfo());
        model.addAttribute("listaIntentos", masterMindService.masterMind.getListaIntentos());
        model.addAttribute("estadoJuego", masterMindService.masterMind.getEstadoJuego());

        model.addAttribute("intentosRestantes", 
            masterMindService.masterMind.getMaxIntentos() - 
            masterMindService.masterMind.getListaIntentos().size()); 

        model.addAttribute("numeroSecreto", masterMindService.masterMind.getNumeroSecreto()); //NUMERO SECRETO
        return "juegoView"; 
    }

    @PostMapping("/juego")
    public String newTry(@ModelAttribute FormInfo formInfo, Model model) {
        String error = masterMindService.comprobarIntento(formInfo.getIntento());
        if (error != null) {
            System.out.println("Ha habido un error");
            model.addAttribute("formInfo", new FormInfo());
            model.addAttribute("error"  , error);
            model.addAttribute("listaIntentos", masterMindService.masterMind.getListaIntentos());
            model.addAttribute("estadoJuego", masterMindService.masterMind.getEstadoJuego());

            model.addAttribute("intentosRestantes", 
            masterMindService.masterMind.getMaxIntentos() - 
            masterMindService.masterMind.getListaIntentos().size()); 

            model.addAttribute("numeroSecreto", masterMindService.masterMind.getNumeroSecreto()); //NUMERO SECRETO

            return "juegoView";
        }
        return "redirect:/juego";
    }

    @GetMapping("/nuevoJuego")
    public String newGame() {
        masterMindService.nuevoJuego();
        return "redirect:/juego";
    }
}
