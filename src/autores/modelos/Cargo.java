/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package autores.modelos;

/**
 *
 * @author estudiante
 */
public enum Cargo {
    TITULAR("Titular"),
    ASOCIADO("Asociado"),
    ADJUNTO("Adjunto"),
    JTP("Jefe Trabajos Practicos"),
    ADG("Ayudante docente graduado");
    
    
    private String nombre;

    private Cargo(String nombre) {
        this.nombre = nombre;
    }

    public String verNombre() {
        return nombre;
    }
    
    
    
    
}