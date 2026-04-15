/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.projetoformulario1;

import java.util.Scanner;
import java.util.ArrayList;

public class Projetoformulario1 {

    public static void main(String[] args) {
        
        Scanner leia = new Scanner(System.in);
        ArrayList<Pessoa> listPessoas = new ArrayList<>();

        String opcao = "s";
        while (opcao.equalsIgnoreCase("s")) {
            System.out.print("Nome: ");
            String nome = leia.nextLine();
            
             if (nome.matches("[a-zA-Z ]+")) {
                
            }else{
            System.out.println("Erro: Digite apenas letras!");
                break;
            }

            String email;
            while(true){
            System.out.print("Email: ");
                email = leia.nextLine();
                //Estou informando que se o email nao estiver @ vai encerrar o programa
               if (email.contains("@")|| email.startsWith("@")||email.endsWith("@")){
                    break;
                }else{
                   System.out.println("Erro, EMAIL Invalido! faltando ou sem '@'");
                }
            }   
               
            String sexo;
            while(true){
                System.out.print("Sexo: M/F ");
                sexo = leia.nextLine();
                
                if (!sexo.trim().isEmpty()){//Se der ENTER num campo vazio nao vai dar erro
                    char letra = Character.toUpperCase(sexo.charAt(0));
                
                    if (letra =='M'|| letra=='F'){
                        sexo = String.valueOf(letra);//Converti para string a VAR letra
                        break;
                        }else{
                        System.out.println("Sexo invalido digite M ou F");
                    }
                     
                }
            }
            String celular;
            while(true){
                System.out.print("Celular: ");
                celular = leia.nextLine();

                if (celular.matches("\\d{11}")){ //precisa ter 11 numeros para passar
                    break;
                }else{
                    System.out.println("Erro numero invalido!: Digite o numero com DDD! ");
                }
            }
            
            String telefone;
            while(true){
                System.out.print("Telefone: ");
                telefone = leia.nextLine();

                if (telefone.matches("\\d{8}|\\d{11}")){  //precisa ter 8 ou 11 numeros para passar  
                    break;
                }else{
                    System.out.println("Numero invalido! [Digite 8 numeros para telefone (fixo) ou numero do celular com DDD! ");
                }
            }
            

            // AQUI ESTOU ADICIONANDO AS PESSOAS NO MEU ARRAY
            Pessoa p = new Pessoa(nome, email, sexo, celular, telefone);
            listPessoas.add(p);

            System.out.print("Deseja cadastrar outra pessoa [S/N]? ");
            opcao = leia.nextLine();
            
            System.out.println("---NOVO CADASTRO---");
        }

        // MOSTRANDO AS PESSOAS CADASTRADAS
        System.out.println("\n=== Pessoas Cadastradas ===");
        for (Pessoa pessoa : listPessoas) {
            pessoa.mostrarInformacoes();
        }
        leia.close();
    }
}
