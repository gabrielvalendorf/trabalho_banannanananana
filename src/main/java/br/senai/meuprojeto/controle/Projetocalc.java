package br.senai.meuprojeto.controle;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

// http://localhost:8080/banana/12/setembro/2026
@RestController
@RequestMapping("calc")
public class Projetocalc {

    // @RequestParam: Extrai os query params (?n1=X&n2=Y) da URL
    @GetMapping("somar")
    public String somar(@RequestParam double n1, @RequestParam double n2){
        double resultado = n1 + n2;
        return "Resultado da soma: " +resultado;
    }
    @GetMapping("subtrair")
    public String subtrair(@RequestParam double n1, @RequestParam double n2){
        double resultado = n1 - n2;
        return "Resultado da subtração: " +resultado;
    }

    @GetMapping("mult")
    public String mult(@RequestParam double n1, @RequestParam double n2){
        double resultado = n1 * n2;
        return "Resultado da multiplicação: " +resultado;
    }

    @GetMapping("div")
    public String div(@RequestParam double n1, @RequestParam double n2){
        double resultado = n1 / n2;
        return "Resultado da divisão: " +resultado;
    }
}
