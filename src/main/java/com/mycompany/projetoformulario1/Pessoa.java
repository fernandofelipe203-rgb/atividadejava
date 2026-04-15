/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author fernando felipe
 */
package com.mycompany.projetoformulario1;

public class Pessoa {
    String nome;
    String email;
    String sexo;
    String celular;
    String telefone;

    // Estou salvando eles na classe
    public Pessoa(String nome, String email,String sexo, String celular, String telefone) {
        this.nome = nome;
        this.sexo = sexo;
        this.email = email;
        this.celular = celular;
        this.telefone = telefone;
    }

    // Método para mostrar informações
    public void mostrarInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Email: " + email);
        System.out.println("Sexo: " + sexo);
        System.out.println("Celular: " + celular);
        System.out.println("Telefone: " + telefone);
        System.out.println("--------------------");
    }
}
