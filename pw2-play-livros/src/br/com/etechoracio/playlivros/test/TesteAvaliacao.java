package br.com.etechoracio.playlivros.test;

import br.com.etechoracio.playlivros.model.Avaliacao;
import br.com.etechoracio.playlivros.model.Usuario;

import java.time.LocalDateTime;

public class TesteAvaliacao {
    static void main() {
        Usuario horacio = new Usuario();
        horacio.nome = "Horácio Augusto da Silveira";

        Avaliacao avaliacao = new Avaliacao();
        avaliacao.titulo = "Livro excelente";
        avaliacao.aprovado = true;
        avaliacao.data = LocalDateTime.now();
        avaliacao.usuario = horacio;
        avaliacao.estrelas = 5;
        avaliacao.comentario = "Livro excelente, muito bem escrito. Chegou no prazo e bem embalado";
        avaliacao.exibir();
    }
}
