package com.senai.olamundo.repository;

import com.senai.olamundo.model.Contato;
import com.senai.olamundo.utils.Conexao;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ContatoRepository {
    public List<Contato> obterContatos() throws SQLException {
        List<Contato> contatos = new ArrayList<>();

        String query = """
                SELECT id
                       ,nome
                       ,numero
                FROM contatos
                """;

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(query)){

            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                contatos.add(new Contato(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("numero")
                ));
            }
        }
        return contatos;
    }

    public Contato cadastrarContato(Contato contato) throws SQLException{
        String command = """
                INSERT INTO contatos
                (nome, numero)
                VALUES
                (?,?)
                """;
        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(command,
                Statement.RETURN_GENERATED_KEYS)){
            stmt.setString(1,contato.getNome());
            stmt.setString(2,contato.getNumero());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();

            if(rs.next()){
                contato.setId(rs.getInt(1));
                return contato;
            }
        }
        return null;
    }

    public void atualizarContato(Contato contato) throws SQLException{
        String command = """
                UPDATE contatos
                set nome = ?,
                numero = ?
                WHERE
                id  = ?
                """;

        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(command)){
            stmt.setString(1,contato.getNome());
            stmt.setString(2,contato.getNumero());
            stmt.setInt(3,contato.getId());
            stmt.executeUpdate();
        }
    }

    public Contato buscarContatoPorId(int id) {
        // LÓGICA DE buscar por ID;
        return new Contato();
    }

    public void deletarPorId(int id) {
    }

    public boolean contatoExiste(int id) {
        return false;
    }
}
