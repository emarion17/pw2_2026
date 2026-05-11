package br.com.etechoracio.playlivros.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Avaliacao {
    public int estrelas;
    public String titulo;
    public LocalDateTime data;
    public String comentario;
    public Usuario usuario;
    private boolean aprovado;

    public void aprovar(){
        this.aprovado = true;
    }

    public void exibir(){
        if(aprovado) {
            System.out.println(usuario.nome);
            System.out.println(estrelas + " estrelas " + titulo);
            System.out.println("Avaliado em " + obterDataPorExtenso());
            System.out.println(comentario);
        }
    }

    public String obterDataPorExtenso(){
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("d 'de' MMMM 'de' yyyy");
        String resultado = formatador.format(data);
        return resultado;
    }

    public void adicionar(int nota){
        this.estrelas = nota;
    }
    public void adicionar(int nota, String comentario){
        this.estrelas = nota;
        this.comentario = comentario;
    }
    public void adicionar(int nota,String titulo, String comentario){
        this.estrelas = nota;
        this.titulo = titulo;
        this.comentario = comentario;
    }

}
