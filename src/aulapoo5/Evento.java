/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aulapoo5;

/**
 *
 * @author 99902
 */
public class Evento {
    private String nome;
    private String data;
    private String local;
    private alunoAvancado alunoAvancado;
    private Instrumento instrumento;
    
     public Evento(String nome, String data, String local, alunoAvancado alunoAvancado, Instrumento instrumento) {
        this.nome = nome;
        this.data = data;
        this.local = local;
        this.alunoAvancado = alunoAvancado;
        this.instrumento = instrumento;
    }

    /**
     * @return the nome
     */
    public String getNome() {
        return nome;
    }

    /**
     * @param nome the nome to set
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * @return the data
     */
    public String getData() {
        return data;
    }

    /**
     * @param data the data to set
     */
    public void setData(String data) {
        this.data = data;
    }

    /**
     * @return the local
     */
    public String getLocal() {
        return local;
    }

    /**
     * @param local the local to set
     */
    public void setLocal(String local) {
        this.local = local;
    }

    /**
     * @return the alunoAvancado
     */
    public alunoAvancado getAlunoAvancado() {
        return alunoAvancado;
    }

    /**
     * @param alunoAvancado the alunoAvancado to set
     */
    public void setAlunoAvancado(alunoAvancado alunoAvancado) {
        this.alunoAvancado = alunoAvancado;
    }

    /**
     * @return the instrumento
     */
    public Instrumento getInstrumento() {
        return instrumento;
    }

    /**
     * @param instrumento the instrumento to set
     */
    public void setInstrumento(Instrumento instrumento) {
        this.instrumento = instrumento;
    }

}
