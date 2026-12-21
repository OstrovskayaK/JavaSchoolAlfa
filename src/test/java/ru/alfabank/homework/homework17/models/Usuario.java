package ru.alfabank.homework.homework17.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
//@NoArgsConstructor
//@AllArgsConstructor
public class Usuario {

    private String nome;
    private String email;
    private String password;
    private String administrador;

    public Usuario() {}

    public Usuario(String nome, String email, String password, String administrador) {
        this.nome          = nome;
        this.email         = email;
        this.password      = password;
        this.administrador = administrador;
    }

    public String getNome()          { return nome; }
    public void   setNome(String v)  { this.nome = v; }

    public String getEmail()         { return email; }
    public void   setEmail(String v) { this.email = v; }

    public String getPassword()      { return password; }
    public void   setPassword(String v) { this.password = v; }

    public String getAdministrador()      { return administrador; }
    public void   setAdministrador(String v) { this.administrador = v; }

}
