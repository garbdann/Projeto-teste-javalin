package br.edu.ifpr.pgua.eic.tads;

import java.util.ArrayList;

import br.edu.ifpr.pgua.eic.tads.controllers.CadastroController;
import br.edu.ifpr.pgua.eic.tads.controllers.IndexController;
import br.edu.ifpr.pgua.eic.tads.models.Agenda;
import br.edu.ifpr.pgua.eic.tads.models.Contato;
import br.edu.ifpr.pgua.eic.tads.utils.JavalinUtils;

public class App {
    public static ArrayList<Contato> databaseContato = new ArrayList<>();
    public static void main( String[] args ){
        var app = JavalinUtils.makeApp(7000);

        CadastroController cadastroController = new CadastroController();
        IndexController indexController = new IndexController();
        
        app.get("/", indexController.get);
        app.get("/cadastro", cadastroController.get);

        Agenda agenda = new Agenda("info24", "online");
        Contato contato = new Contato("Augusto", "Augustinho123@gmail.com", "0000");
        
        agenda.adicionarContato(contato);

        System.out.println(agenda);
        
    }
}
