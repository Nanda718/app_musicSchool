/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aulapoo5;

/**
 *
 * @author 99902
 */
public class Instrumento {
    private String nomeInstrumento;
    private String tipoInstrumento;
    
     public Instrumento(String nome, String tipo) {
        this.nomeInstrumento = nome;
        this.tipoInstrumento = tipo;
     }

    /**
     * @return the nomeInstrumento
     */
    public String getNomeInstrumento() {
        return nomeInstrumento;
    }

    /**
     * @param nomeInstrumento the nomeInstrumento to set
     */
    public void setNomeInstrumento(String nomeInstrumento) {
        this.nomeInstrumento = nomeInstrumento;
    }

    /**
     * @return the tipoInstrumento
     */
    public String getTipoInstrumento() {
        return tipoInstrumento;
    }

    /**
     * @param tipoInstrumento the tipoInstrumento to set
     */
    public void setTipoInstrumento(String tipoInstrumento) {
        this.tipoInstrumento = tipoInstrumento;
    }
}
