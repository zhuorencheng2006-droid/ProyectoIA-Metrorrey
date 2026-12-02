package com.example.metrorrey;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class RutaController {
    AEstrella funcion=new AEstrella();
    @GetMapping("/api/ruta")
    public List<String> calcularRuta(@RequestParam String origen, @RequestParam String destino,@RequestParam String tiempo){
        boolean esLluvia= tiempo.equals("LLuvia");
        return funcion.aEstrella(origen,destino,esLluvia);
    }
}