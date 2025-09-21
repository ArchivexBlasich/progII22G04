
package publicaciones.modelos;

import grupos.modelos.MiembroEnGrupo;
import idiomas.modelos.Idioma;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import lugares.modelos.Lugar;
import palabrasclaves.modelos.PalabraClave;
import tipos.modelos.Tipo;


public class Publicacion implements Comparable<Publicacion>{
    private String titulo;
    private LocalDate fechaPublicacion;
    private String enlace;
    private String resumen;
    private MiembroEnGrupo miembrosEnGrupos;
    private Tipo tipo;
    private Idioma idioma;
    private Lugar lugar;
    private List<PalabraClave> listaPalabraClaves;
    private LocalDate fecha;
    private String patron="dd/MM/yyyy";
    private String fFormateada;
    


    public Publicacion(String titulo, MiembroEnGrupo miembrosEnGrupos, LocalDate fechaPublicacion, Tipo tipo, Idioma idioma, Lugar lugar, List<PalabraClave> listaPalabraClaves, String enlace, String resumen) {
        this.titulo = titulo;
        this.fechaPublicacion = fechaPublicacion;
        this.enlace = enlace;
        this.resumen = resumen;
        this.miembrosEnGrupos= miembrosEnGrupos;
        this.tipo = tipo;
        this.idioma = idioma;
        this.lugar = lugar;
        this.listaPalabraClaves = listaPalabraClaves;
        this.fFormateada=fechaPublicacion.format(DateTimeFormatter.ofPattern(patron));
    }

    public LocalDate verFecha() {
        return fecha;
    }

    public void asignarFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
       
    
    public String verTitulo() {
        return titulo;
    }

    public void asignarTitulo(String titulo) {
        this.titulo = titulo;
    }

    public LocalDate verFechaPublicacion() {
        return fechaPublicacion;
    }

    public void asignarFechaPublicacion(LocalDate fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }

    public String verEnlace() {
        return enlace;
    }

    public void asignarEnlace(String enlace) {
        this.enlace = enlace;
    }

    public String verResumen() {
        return resumen;
    }

    public void asignarResumen(String resumen) {
        this.resumen = resumen;
    }

    public Tipo verTipo() {
        return tipo;
    }

    public void asignarTipo(Tipo tipo) {
        this.tipo = tipo;
    }

    public Idioma verIdioma() {
        return idioma;
    }

    public void asignarIdioma(Idioma idioma) {
        this.idioma = idioma;
    }

    public Lugar verLugar() {
        return lugar;
    }

    public void asignarLugar(Lugar lugar) {
        this.lugar = lugar;
    }

    public List<PalabraClave> verListaPalabraClaves() {
        return listaPalabraClaves;
    }

    public void asignarListaPalabraClaves(List<PalabraClave> listaPalabraClaves) {
        this.listaPalabraClaves = listaPalabraClaves;
    }

    public MiembroEnGrupo verMiembrosEnGrupos() {
        return miembrosEnGrupos;
    }

    public void asignarMiembrosEnGrupos(MiembroEnGrupo miembrosEnGrupos) {
        this.miembrosEnGrupos = miembrosEnGrupos;
    }
    
    
    
    public void mostrar(){
        System.out.println("Título: " + titulo +
                           "\nAutor: " + miembrosEnGrupos.verAutor().verApellidos() + ", " + miembrosEnGrupos.verAutor().verNombres()  +
                           "\nGrupo: " + miembrosEnGrupos.verGrupo().verNombre() +
                           "\nRol: " + miembrosEnGrupos.verRol().verNombre() +
                           "\nFecha de Publicación: " + fFormateada +
                           "\nTipo: " + tipo.verNombre() +
                           "\nIdioma: " + idioma.verNombre() +
                           "\nLugar: " + lugar.verNombre() +
                           "\nPalabra claves" +
                           "\n--------------");
        for(PalabraClave unaPalabraClave : listaPalabraClaves)
        {
            System.out.println("     " + unaPalabraClave.verNombre());
        }
        System.out.println("Enlace: " + enlace +
                           "\nResumen: " + resumen);
        
    }
    @Override
    public int hashCode() {
        int hash = 5;
        hash = 59 * hash + Objects.hashCode(this.titulo);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Publicacion other = (Publicacion) obj;
        return Objects.equals(this.titulo, other.titulo);
    }

    @Override
    public int compareTo(Publicacion o) {
        return this.titulo.trim().toLowerCase().compareTo(o.verTitulo().trim().toLowerCase());
    }
    
    
    
}
