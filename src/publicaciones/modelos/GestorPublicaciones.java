/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package publicaciones.modelos;

import autores.modelos.Autor;
import autores.modelos.GestorAutores;
import grupos.modelos.GestorGrupos;

import grupos.modelos.MiembroEnGrupo;
import grupos.modelos.Rol;
import idiomas.modelos.GestorIdiomas;
import idiomas.modelos.Idioma;
import idiomas.modelos.OrdAlfabNombre;
import interfaces.IGestorAutores;
import interfaces.IGestorGrupos;
import interfaces.IGestorIdiomas;
import interfaces.IGestorLugares;
import interfaces.IGestorPalabrasClaves;
import interfaces.IGestorPublicaciones;
import interfaces.IGestorTipos;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import lugares.modelos.GestorLugares;
import lugares.modelos.Lugar;
import palabrasclaves.modelos.GestorPalabrasClaves;
import palabrasclaves.modelos.PalabraClave;
import tipos.modelos.GestorTipos;
import tipos.modelos.Tipo;

/**
 *
 * @author Matias
 */
public class GestorPublicaciones implements IGestorPublicaciones{

    private static GestorPublicaciones gestor;
    private List<Publicacion> listaDePublicaciones = new ArrayList<>();
    public static final String NOMBRE_ARCHIVO = "Publicaciones.txt";
    public static final char SEPARADOR = ',';
    public static final char SEPARADOR2 = '-';

    
    private GestorPublicaciones() {
        this.leerArchivo();
    }
    
    public static GestorPublicaciones crear() {
        if (gestor == null)
            gestor = new GestorPublicaciones();
            return gestor;
}

    @Override
    public String nuevaPublicacion(String titulo, MiembroEnGrupo miembroEnGrupo, LocalDate fechaPublicacion, Tipo tipo, Idioma idioma, Lugar lugar, List<PalabraClave> palabrasClaves, String enlace, String resumen) {
        if(titulo!=null && !titulo.isEmpty()){
                if(miembroEnGrupo!= null){
                    if(fechaPublicacion !=null){
                        if(tipo!=null){
                            if(idioma!=null){
                                if(lugar!=null){
                                    if(palabrasClaves != null && !palabrasClaves.isEmpty()){
                                        if(enlace!=null && !enlace.isEmpty()){
                                                if(resumen!=null && !resumen.isEmpty()){
                                                        Publicacion unaPublicacion = new Publicacion(titulo,miembroEnGrupo,fechaPublicacion, tipo, idioma,lugar,palabrasClaves,enlace,resumen);
                                                        if(!listaDePublicaciones.contains(unaPublicacion)){
                                                            listaDePublicaciones.add(unaPublicacion);
                                                            String resultado = this.escribirArchivo();
                                                            if(resultado.equals(ESCRITURA_OK))
                                                                return IGestorPublicaciones.EXITO;
                                                            else if(resultado.equals(ESCRITURA_ERROR))
                                                                return resultado;
                                                            else
                                                                return PROBLEMAS_ES;                                                          
                                                        }else return IGestorPublicaciones.PUBLICACIONES_DUPLICADAS; 
                                                }else return IGestorPublicaciones.ERROR_RESUMEN;   
                                        }else return IGestorPublicaciones.ERROR_ENLACE;                                    
                                    }else return IGestorPublicaciones.ERROR_PALABRAS_CLAVES;
                                }else return IGestorPublicaciones.ERROR_LUGAR;                            
                            }else return IGestorPublicaciones.ERROR_IDIOMA;               
                        }else return IGestorPublicaciones.ERROR_TIPO;
                    }else return IGestorPublicaciones.ERROR_FECHA;
                }else return IGestorPublicaciones.ERROR_MIEMBRO_EN_GRUPO;
        }else return IGestorPublicaciones.ERROR_TITULO;
    }

    @Override
    public String modificarPublicacion(Publicacion publicacion, MiembroEnGrupo miembroEnGrupo, LocalDate fechaPublicacion, Tipo tipo, Idioma idioma, Lugar lugar, List<PalabraClave> palabrasClaves, String enlace, String resumen) {
        if(publicacion!=null){
                if(miembroEnGrupo!= null){
                    if(fechaPublicacion!=null){
                        if(tipo!=null){
                            if(idioma!=null){
                                if(lugar!=null){
                                    if(palabrasClaves != null && !palabrasClaves.isEmpty()){
                                        if(enlace!=null && !enlace.isEmpty()){
                                                if(resumen!=null && !resumen.isEmpty()){
                                                        int posicion = listaDePublicaciones.indexOf(publicacion);
                                                        Publicacion publicacionModificada = new Publicacion(publicacion.verTitulo(), miembroEnGrupo, fechaPublicacion, tipo, idioma, lugar, palabrasClaves, enlace, resumen);
                                                        
                                                        this.listaDePublicaciones.remove(publicacion);
                                                        this.listaDePublicaciones.add(posicion, publicacionModificada);
                                                        String resultado = this.escribirArchivo();
                                                            if(resultado.equals(ESCRITURA_OK))
                                                                return IGestorPublicaciones.EXITO;
                                                            else if(resultado.equals(ESCRITURA_ERROR))
                                                                return resultado;
                                                            else
                                                                return PROBLEMAS_ES;
                                                }else return IGestorPublicaciones.ERROR_RESUMEN; 
                                        }else return IGestorPublicaciones.ERROR_ENLACE;                                    
                                    }else return IGestorPublicaciones.ERROR_PALABRAS_CLAVES;
                                }else return IGestorPublicaciones.ERROR_LUGAR;                            
                            }else return IGestorPublicaciones.ERROR_IDIOMA;               
                        }else return IGestorPublicaciones.ERROR_TIPO;
                    }else return IGestorPublicaciones.ERROR_FECHA;
                }else return IGestorPublicaciones.ERROR_MIEMBRO_EN_GRUPO;
        }else return IGestorPublicaciones.PUBLICACION_INEXISTENTE;        
    }
    
    

    @Override
    public boolean hayPublicacionesConEstaPalabraClave(PalabraClave palabraClave) {
        for(Publicacion unaPublicacion: listaDePublicaciones){
            if(unaPublicacion.verListaPalabraClaves().contains(palabraClave))
            return true;
        }
        return false;
    }

    @Override
    public boolean hayPublicacionesConEsteLugar(Lugar lugar) {
        for(Publicacion unaPublicacion: listaDePublicaciones){
            if(unaPublicacion.verLugar().equals(lugar))
            return true;
        }
        return false;
    }

    @Override
    public boolean hayPublicacionesConEsteIdioma(Idioma idioma) {
        for(Publicacion unaPublicacion: listaDePublicaciones){
            if(unaPublicacion.verIdioma().equals(idioma))
            return true;
        }
        return false;
    }

    @Override
    public boolean hayPublicacionesConEsteTipo(Tipo tipo) {
        for(Publicacion unaPublicacion: listaDePublicaciones){
            if(unaPublicacion.verTipo().equals(tipo))
            return true;
        }
        return false;
    }

    @Override
    public boolean hayPublicacionesConEsteAutor(Autor autor) {
        if(autor != null){
            for(Publicacion unaPublicacion: this.listaDePublicaciones){
                if(unaPublicacion.verMiembrosEnGrupos().verAutor().equals(autor))
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean existeEstaPublicacion(Publicacion publicacion) {
        if(listaDePublicaciones.contains(publicacion))
            return true;
        else
            return false;
    }

    @Override
    public List<Publicacion> verPublicaciones(){
        Collections.sort(listaDePublicaciones);
        return listaDePublicaciones;
    }
  

    @Override
    public String borrarPublicacion(Publicacion publicacion) {
        if(this.existeEstaPublicacion(publicacion)){
            this.listaDePublicaciones.remove(publicacion);
            String resultado = this.escribirArchivo();
                if(resultado.equals(IGestorPublicaciones.ESCRITURA_OK))
                    return IGestorPublicaciones.EXITO;
                else if(resultado.equals(ESCRITURA_ERROR))
                    return resultado;
                else
                    return IGestorPublicaciones.PROBLEMAS_ES;
        }else return IGestorPublicaciones.PUBLICACION_INEXISTENTE;
    }

    @Override
    public List<Publicacion> buscarPublicaciones(String titulo) {
        List<Publicacion> lista = new ArrayList<>();
        for(Publicacion publicacion : listaDePublicaciones){
            if(publicacion.verTitulo().trim().toLowerCase().contains(titulo.trim().toLowerCase()))
                lista.add(publicacion);
        }
        
        Collections.sort(lista);
        return lista;
    }
    
     private File obtenerArchivo(){
        File file = new File(NOMBRE_ARCHIVO);
        try{
            if (!file.exists())
                file.createNewFile();
            return file;
            
        }
        catch(IOException e){
            return null;
        }
    }
    
        private String escribirArchivo(){
        File file = this.obtenerArchivo();
        if(file != null){
            try{
                FileWriter fw = new FileWriter(file);
                BufferedWriter bw = new BufferedWriter(fw);
                Collections.sort(listaDePublicaciones); /*ordeno la lista de manera alfabetica 
                                              antes de agregar los Tipos al archivo, por si la lista ha 
                                              sido ordana por otro criterio anteriomente */
                for(Publicacion unaPublicacion : listaDePublicaciones){                   
                    String cadena= unaPublicacion.verTitulo() + this.SEPARADOR;
                    cadena+= unaPublicacion.verFechaPublicacion().toString() + this.SEPARADOR;
                    cadena+= unaPublicacion.verEnlace() + this.SEPARADOR;
                    cadena+= unaPublicacion.verResumen() + this.SEPARADOR;
                    cadena+=Integer.toString(unaPublicacion.verMiembrosEnGrupos().verAutor().verDni())+ this.SEPARADOR + unaPublicacion.verMiembrosEnGrupos().verGrupo().verNombre() + this.SEPARADOR +  unaPublicacion.verMiembrosEnGrupos().verRol()+this.SEPARADOR;
                    cadena+= unaPublicacion.verTipo().verNombre()+ this.SEPARADOR;
                    cadena+= unaPublicacion.verIdioma().verNombre()+this.SEPARADOR;
                    cadena+= unaPublicacion.verLugar().verNombre()+ this.SEPARADOR;
                    int tamañoVectorPublicacion = unaPublicacion.verListaPalabraClaves().size();
                    for(int i= 0; i< tamañoVectorPublicacion; i++)
                        if(i < tamañoVectorPublicacion - 1)
                            cadena+=unaPublicacion.verListaPalabraClaves().get(i).verNombre() + this.SEPARADOR2; 
                        else
                            cadena+=unaPublicacion.verListaPalabraClaves().get(i).verNombre();
                    bw.write(cadena);
                    bw.newLine();
                }
                
                bw.close();
                return ESCRITURA_OK;
            }
            catch(IOException ioe){
                return ESCRITURA_ERROR;
            }
        }
        else
            return CREACION_ERROR;
    }

    @Override
    public void mostrar(Comparator<Publicacion> cmp) {
        Collections.sort(listaDePublicaciones, cmp);
        for(Publicacion unaPublicacion: listaDePublicaciones){
            unaPublicacion.mostrar();
        }
    }
    
   private String leerArchivo(){
    IGestorPalabrasClaves gestorDPC= GestorPalabrasClaves.crear();
    IGestorGrupos gestorDeGrupos= GestorGrupos.crear();
    IGestorAutores gestorDeAutores= GestorAutores.crear();
    IGestorTipos gestorDeTipos= GestorTipos.crear();
    IGestorIdiomas gestorDeIdiomas= GestorIdiomas.crear();
    IGestorLugares gestoDeLugares= GestorLugares.crear();
        File file = this.obtenerArchivo();
        if(file != null){
            try{
                FileReader fr = new FileReader(file);
                BufferedReader br = new BufferedReader(fr);
                String linea;
                try{
                    while((linea = br.readLine()) != null){
                        String[] cadenas = linea.split(","); //Separo las cadenas
                        String[] fechaDePublicacion= cadenas[1].split("-"); //Separo la fecha
                        String[] cadenaPalabrasClaves= cadenas[10].split("-"); //Separo las palabras claves
                        
                        List<PalabraClave> listaPalabrasClaves= new ArrayList<>();
                        for(int i=0; i<cadenaPalabrasClaves.length ; i++){
                            listaPalabrasClaves.add(gestorDPC.verPalabraClave(cadenaPalabrasClaves[i]));
                        }
                        if(cadenas[6].equals("Administrador")){
                            Publicacion unaPublicion = new Publicacion(cadenas[0],new MiembroEnGrupo(gestorDeAutores.verAutor( Integer.parseInt(cadenas[4])),gestorDeGrupos.verGrupo(cadenas[5]), Rol.ADMINISTRADOR),LocalDate.of(Integer.parseInt(fechaDePublicacion[0]),Integer.parseInt(fechaDePublicacion[1]), Integer.parseInt(fechaDePublicacion[2])),gestorDeTipos.verTipo(cadenas[7]),gestorDeIdiomas.verIdioma(cadenas[8]),gestoDeLugares.verLugar(cadenas[9]),listaPalabrasClaves,cadenas[2],cadenas[3]);
                            listaDePublicaciones.add(unaPublicion);
                        }else{


                            Publicacion unaPublicion = new Publicacion(cadenas[0],new MiembroEnGrupo(gestorDeAutores.verAutor(Integer.parseInt(cadenas[4])),gestorDeGrupos.verGrupo(cadenas[5]), Rol.COLABORADOR), LocalDate.of(Integer.parseInt(fechaDePublicacion[0]),Integer.parseInt(fechaDePublicacion[1]), Integer.parseInt(fechaDePublicacion[2])),gestorDeTipos.verTipo(cadenas[7]),gestorDeIdiomas.verIdioma(cadenas[8]),gestoDeLugares.verLugar(cadenas[9]),listaPalabrasClaves,cadenas[2],cadenas[3]);
                            listaDePublicaciones.add(unaPublicion);

                        }
                        
                    }
                    br.close();
                    return IGestorPublicaciones.LECTURA_OK;
                }
                catch(IOException ioe){
                    return IGestorPublicaciones.LECTURA_ERROR;
                }
            }
            catch(FileNotFoundException fnfe){
                 return IGestorPublicaciones.PROBLEMAS_ES;   
            }
    }
    else
        return IGestorPublicaciones.CREACION_ERROR;
    }
        
    
    
}
