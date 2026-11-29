package com.uespi.cadastro_aluno.repository;

import com.uespi.cadastro_aluno.model.Aluno;
import com.opencsv.CSVWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class AlunoCSV {

    // Grava os alunos em ListagemAlunos.csv, na pasta do projeto.
    // Retorna o arquivo gerado.
    public static File salvarCSV(List<Aluno> alunos) throws IOException {
        File arquivo = new File("ListagemAlunos.csv");

        try (Writer out = new OutputStreamWriter(new FileOutputStream(arquivo), StandardCharsets.UTF_8);
             CSVWriter writer = new CSVWriter(out, ',',
                     CSVWriter.DEFAULT_QUOTE_CHARACTER,
                     CSVWriter.DEFAULT_ESCAPE_CHARACTER,
                     CSVWriter.DEFAULT_LINE_END)) {

            writer.writeNext(new String[]{"Matricula", "Nome", "Idade", "Data Nascimento", "Telefone", "CPF"});

            for (Aluno x : alunos) {
                writer.writeNext(new String[]{
                        String.valueOf(x.getMatricula()),
                        x.getNome(),
                        String.valueOf(x.getIdade()),
                        String.valueOf(x.getDataNascimento()),
                        x.getTelefone(),
                        x.getCPF()
                });
            }
        }
        return arquivo;
    }
}
