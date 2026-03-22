package br.com.fiap.model;

import java.util.*;

public class User extends EntidadeBase {
    private String email;
    private String senha;
    private Role role;
    private String token;
    private List<Empresa> empresas;
    private List<Carteira> carteiras;

    public User() {
        this.empresas = new ArrayList<>();
        this.carteiras = new ArrayList<>();
    }

    public User(Long id, String nome, String email, String senha, Role role, String token) {
        super(id, nome);
        this.email = email;
        this.senha = senha;
        this.role = role;
        this.token = token;
        this.empresas = new ArrayList<>();
        this.carteiras = new ArrayList<>();
    }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }

    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public List<Empresa> getEmpresas() { return empresas; }
    public List<Carteira> getCarteiras() { return carteiras; }

    public void adicionarEmpresa(Empresa empresa) {
        empresas.add(empresa);
    }

    public void adicionarCarteira(Carteira carteira) {
        carteiras.add(carteira);
    }

    @Override
    public void exibirInfo() {
        System.out.println("Usuário: " + nome + " | Email: " + email + " | Role: " + role);
    }

    @Override
    public String toString() {
        return "User{id= " + id + ", nome= '" + nome + "', email= '" + email + "'}";
    }

}
