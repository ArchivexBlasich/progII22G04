/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tipos.modelos;

import interfaces.IGestorPublicaciones;
import interfaces.IGestorTipos;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import publicaciones.modelos.GestorPublicaciones;


/**
 *
 * @author estudiante
 */
public class GestorTipos implements IGestorTipos{
    private static GestorTipos gestor;
    private List<Tipo> listaTipo = new ArrayList<>();
    public static final String NOMBRE_ARCHIVO = "Tipos.txt";
    public static final char SEPARADOR = ',';
    
    
    
    private GestorTipos() {
        this.leerArchivo();
    }
    
    
    
    public static GestorTipos crear() {
        if (gestor == null)
            gestor = new GestorTipos();
        return gestor;
}
    
    @Override
    public String nuevoTipo(String nombre){
        if(nombre!=null){
        if(!nombre.isEmpty()){
            Tipo tipoNuevo = new Tipo(nombre);
            if(!listaTipo.contains(tipoNuevo)){
               listaTipo.add(tipoNuevo);
               String resultado = this.escribirArchivo();
               if(resultado.equals(ESCRITURA_OK))
                   return EXITO;
               else if(resultado.equals(ESCRITURA_ERROR))
                   return resultado;
               else
                   return PROBLEMAS_ES;                
            }
            else return TIPOS_DUPLICADOS;
        }
        }
        return ERROR_NOMBRE;
    }
    
    @Override
    public List<Tipo> verTipos(){
        Collections.sort(listaTipo);
        return listaTipo;
    }
    
    @Override
    public Tipo verTipo(String nombre){
        for(Tipo unTipo: listaTipo){
            if(unTipo.verNombre().equals(nombre))
                return unTipo;
            }
        return null;

    }

    @Override
    public String borrarTipo(Tipo tipo) {
        IGestorPublicaciones GestorDePublicaciones= GestorPublicaciones.crear();
        if(this.existeEsteTipo(tipo)){
            if(!GestorDePublicaciones.hayPublicacionesConEsteTipo(tipo)){
                this.listaTipo.remove(tipo);
                String resultado = this.escribirArchivo();
                if(resultado.equals(ESCRITURA_OK))
                    return EXITO;
                else if(resultado.equals(ESCRITURA_ERROR))
                    return resultado;
                else
                    return PROBLEMAS_ES;
            }else 
                return TIPO_CON_PUBLICACION;
        }
        else 
            return TIPO_INEXISTENTE;
    }

    @Override
    public List<Tipo> buscarTipos(String nombre) {
        List<Tipo> coincidencia = new ArrayList<>();
        for(Tipo unTipo: this.listaTipo){
            if(unTipo.verNombre().trim().toLowerCase().contains(nombre.trim().toLowerCase())){
                coincidencia.add(unTipo);
            }
        }
        Collections.sort(coincidencia);
        return coincidencia;
    }

    @Override
    public boolean existeEsteTipo(Tipo tipo) { 
        if (this.listaTipo.contains(tipo)) 
            return true;
        else
            return false;
    }

    @Override
    public void mostrar(Comparator<Tipo> cmp) {
        if(!this.listaTipo.isEmpty()){
            Collections.sort(listaTipo, cmp);
            for(Tipo tipo : listaTipo)
                System.out.println("    -" + tipo);
            
        }
        else
            System.out.println("No hay ningun tipo de publicacion actualmente");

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
                Collections.sort(listaTipo); /*ordeno la lista de manera alfabetica 
                                              antes de agregar los Tipos al archivo, por si la lista ha 
                                              sido ordana por otro criterio anteriomente */
                for(Tipo tipo : listaTipo){                   
                    String cadena = tipo.verNombre();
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
    
    
    private String leerArchivo(){
        File file = this.obtenerArchivo();
        if(file != null){
            try{
                FileReader fr = new FileReader(file);
                BufferedReader br = new BufferedReader(fr);
                String cadena;
                try{
                    while((cadena = br.readLine()) != null){
                        Tipo t = new Tipo(cadena);
                        this.listaTipo.add(t);
                    }
                    br.close();
                    return LECTURA_OK;
                }
                catch(IOException ioe){
                    return LECTURA_ERROR;
                }
            }
            catch(FileNotFoundException fnfe){
                 return ARCHIVO_NO_ENCONTRADO;   
            }
    }
    else
        return CREACION_ERROR;
    }
    
    
    
    
}