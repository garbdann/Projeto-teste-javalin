package br.edu.ifpr.pgua.eic.tads.controllers;

import io.javalin.http.Context;
import io.javalin.http.Handler;

public class CadastroController {
    
    public Handler get = (Context ctx)->{
        ctx.render("cadastro.html");
    };
}
