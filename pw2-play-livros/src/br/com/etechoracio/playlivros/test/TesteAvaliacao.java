package br.com.etechoracio.playlivros.test;

import br.com.etechoracio.playlivros.model.Avaliacao;
import br.com.etechoracio.playlivros.model.Usuario;

import java.time.LocalDateTime;

public class TesteAvaliacao {
    static void main() {
        Usuario horacio = new Usuario("Horácio Augusto da Silveira");

        Avaliacao avaliacao = new Avaliacao();
        avaliacao.titulo = "Livro excelente";
        avaliacao.data = LocalDateTime.now();
        avaliacao.usuario = horacio;
        avaliacao.estrelas = 5;
        avaliacao.comentario = "Livro excelente, muito bem escrito. Chegou no prazo e bem embalado";
        avaliacao.adicionar(3, "Para mim que tenho filho maior que 5 anos, não achei interessante");
        avaliacao.aprovar();
        avaliacao.exibir();

    }
}
