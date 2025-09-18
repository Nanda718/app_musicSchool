/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aulapoo5;

/**
 *
 * @author 99902
 */
public class Coordenador extends Professor {
     public Coordenador(String nome, int idade, String especialidade) {
        super(nome, idade, especialidade);
    }

    public void organizarAgenda() {
        System.out.println(getNome() + ", o coordenador está organizando a agenda de aulas.");
    }
}
