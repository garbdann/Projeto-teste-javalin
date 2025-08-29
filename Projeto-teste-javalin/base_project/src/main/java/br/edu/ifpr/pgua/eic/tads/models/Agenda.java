package br.edu.ifpr.pgua.eic.tads.models;

import br.edu.ifpr.pgua.eic.tads.App;

public class Agenda {
    
    private String descricao;
    private String tipo;

    public Agenda(String descricao, String tipo) {
        this.descricao = descricao;
        this.tipo = tipo;
    }

    public void adicionarContato (Contato contato) {
        App.databaseContato.add(contato);
    }

    public String listarContatos(){
        for (Contato contato : App.databaseContato) {
            return contato.toString();
        }

        return null;
    }

    @Override
    public String toString() {
        return "Descrição: " + this.descricao + "\n" +
               "Tipo: " + this.tipo + "\n" + 
               "CONTATO" + "\n" + this.listarContatos();
    }
}
