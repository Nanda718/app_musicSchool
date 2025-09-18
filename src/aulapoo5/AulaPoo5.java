/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aulapoo5;

/**
 *
 * @author 99902
 */
public class AulaPoo5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("Bem vindo ao App Escola de Música");
        
        Aluno aluno1 = new Aluno("João", 18 , "Violão");
        Professor professor1 = new Professor("Maria", 30, "piano");
        Funcionario funcionario1 = new Funcionario("Pedro", 45, "secretário");
        
        alunoAvancado alunoAvancado1 = new alunoAvancado("Ana", 18, "violino");
        Coordenador coordenador1 = new Coordenador("Carlos", 40, "bateria");
        
        Instrumento violao = new Instrumento("Violão", "cordas");
        Sala salaPratica = new Sala(101, 5);

        Aula aula1 = new Aula(professor1, aluno1, salaPratica);
        Evento evento1 = new Evento("Recital", "20/09/2025", "Auditório Principal", alunoAvancado1, violao);
        
        aluno1.apresentar();
        professor1.apresentar();
        funcionario1.apresentar();
        alunoAvancado1.apresentar();
        
        System.out.println("A aula de " + aula1.getAluno().getNome() + " com o professor " + aula1.getProfessor().getNome() + " ocorre na sala " + aula1.getSala() + ".");
        System.out.println(evento1.getInstrumento() + "O evento " + evento1.getNome() + " contará com a apresentação de " + evento1.getAlunoAvancado().getNome() + " tocando"+ evento1.getInstrumento()+  " .");
    }
    
}
