package com.senai.olamundo.service;

import com.senai.olamundo.model.Contato;
import com.senai.olamundo.repository.ContatoRepository;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
public class ContatoService {

    private final ContatoRepository contatoRepository;

    public ContatoService(ContatoRepository contatoRepository){
        this.contatoRepository = contatoRepository;
    }

    public List<Contato> obterContatos() throws SQLException {
        return contatoRepository.obterContatos();
    }

    public Contato salvarContato(Contato contato) throws SQLException{
        return contatoRepository.cadastrarContato(contato);
    }

    public Contato atualizarContato(Contato contato, int id) throws SQLException{
        contato.setId(id);
        contatoRepository.atualizarContato(contato);

        return contato;
    }

    public Contato buscarContatoPorId(int id) throws SQLException {
        return contatoRepository.buscarContatoPorId(id);
    }

    public void deletarPorId(int id) throws SQLException {
        if(!contatoRepository.contatoExiste(id)) {
            throw new RuntimeException("Contato Não existe!");
        }

        contatoRepository.deletarPorId(id);
    }
}
