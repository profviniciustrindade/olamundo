package com.senai.olamundo.controller;

import com.senai.olamundo.OlamundoApplication;
import com.senai.olamundo.dto.ContatoRequisicaoDto;
import com.senai.olamundo.dto.ContatoRespostaDto;
import com.senai.olamundo.model.Contato;
import com.senai.olamundo.service.ContatoService;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/olamundo")
public class OlaMundoController {

    private final ContatoService contatoService;

    public OlaMundoController(ContatoService contatoService){
        this.contatoService = contatoService;
    }

    @GetMapping
    public List<Contato> olaMundo(){
        try{
            return contatoService.obterContatos();
        }catch (SQLException e){
            throw new RuntimeException(e.getMessage());
        }
    }

    @PostMapping
    public ContatoRespostaDto postContato(
            @RequestBody ContatoRequisicaoDto requisicaoDto
            ){
        try{
            return contatoService.salvarContato(requisicaoDto);
        }catch (SQLException e){
            throw new RuntimeException(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public Contato updateContato(
            @PathVariable int id,
            @RequestBody Contato contato
    ){
        try{
            return contato = contatoService.atualizarContato(contato,id);
        }catch (SQLException e){
            throw new RuntimeException(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public Contato buscarContatoPorId(
            @PathVariable int id
    ){
        try{
            return contatoService.buscarContatoPorId(id);
        }catch (SQLException e){
            throw new RuntimeException(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public void deleteCotato(
            @PathVariable int id
    ){
        try{
            contatoService.deletarPorId(id);
        }catch (SQLException | RuntimeException e){
            throw new RuntimeException(e.getMessage());
        }
    }
}
