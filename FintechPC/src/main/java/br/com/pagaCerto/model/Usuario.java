package br.com.pagaCerto.model;
import br.com.pagaCerto.model.ContaPC;
import br.com.pagaCerto.dao.ContaDao;

import java.sql.ResultSet;
import java.sql.SQLException;

public class Usuario {
    private String cpf;
    private String nome;
    private String email;
    private String celular;
    private String senha;





    public Usuario(String cpf, String nome, String email, String celular, String senha) {
        this.cpf = cpf;
        this.nome = nome;
        this.email = email;
        this.celular = celular;
        this.senha = senha;

    }

    public Usuario() {
    }

    public String getCpfUsuario() {
        return cpf;
    }
    public void setCpfUsuario(String cpf) {
        this.cpf = cpf;
    }
    public String getNmUsuario() {
        return nome;
    }
    public void setNmUsuario(String nome) {
        this.nome = nome;
    }

    public String getEmailUsuario() {
        return email;
    }
    public void setEmailUsuario(String email) {
        this.email = email;
    }

    public String getCelularUsuario() {
        return celular;
    }
    public void setCelularUsuario(String celular) {
        this.celular = celular;
    }

    public String getSenhaUsuario() {
        return senha;
    }
    public void setSenhaUsuario(String senha) {
        this.senha = senha;

    }

}
