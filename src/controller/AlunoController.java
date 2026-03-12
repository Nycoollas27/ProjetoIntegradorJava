package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import model.Aluno;
import model.Conexao;

public class AlunoController {

    public void cadastrarAluno(Aluno aluno) {

        String sql = "INSERT INTO aluno (nome, matricula, curso) VALUES (?, ?, ?)";

        try {

            Connection conn = Conexao.conectar();

            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, aluno.getNome());
            stmt.setString(2, aluno.getMatricula());
            stmt.setString(3, aluno.getCurso());

            stmt.execute();
            stmt.close();

            System.out.println("Aluno cadastrado com sucesso!");

        } catch (Exception e) {

            System.out.println("Erro ao cadastrar aluno: " + e.getMessage());

        }

    }

}