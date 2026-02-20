package com.senai.olamundo.service;

import com.senai.olamundo.dto.ContatoRequisicaoDto;
import com.senai.olamundo.dto.ContatoRespostaDto;
import com.senai.olamundo.mapper.ContatoMapper;
import com.senai.olamundo.model.Contato;
import com.senai.olamundo.repository.ContatoRepository;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
public class ContatoService {

    private final ContatoRepository contatoRepository;

    private final ContatoMapper contatoMapper;

    public ContatoService(
            ContatoRepository contatoRepository,
            ContatoMapper contatoMapper){
        this.contatoRepository = contatoRepository;
        this.contatoMapper=contatoMapper;
    }

    public List<Contato> obterContatos() throws SQLException {
        return contatoRepository.obterContatos();
    }

    public ContatoRespostaDto salvarContato(
            ContatoRequisicaoDto requisicaoDto) throws SQLException{

        Contato contato = contatoMapper.paraEntidade(requisicaoDto);

        Contato contatoSalvo = contatoRepository.cadastrarContato(contato);
        ContatoRespostaDto contatoRespostaDto = contatoMapper.paraRespotaDto(contatoSalvo);

        return contatoRespostaDto;
//        return contatoMapper.paraRespotaDto(
//                contatoRepository.cadastrarContato(contato));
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
