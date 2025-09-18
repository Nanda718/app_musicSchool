/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aulapoo5;

/**
 *
 * @author 99902
 */
public class alunoAvancado extends Aluno {
    public alunoAvancado(String nome, int idade, String instrumento) {
        super(nome, idade, instrumento);
    }
    
    @Override
    public void apresentar() {
        System.out.println("Olá, meu nome é " + getNome() + ", sou aluno avançado de " + getInstrumento());
    }
}
