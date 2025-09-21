/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package grupos.modelos;


import autores.modelos.GestorAutores;
import interfaces.IGestorAutores;
import interfaces.IGestorGrupos;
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


/**
 *
 * @author Matias
 */
public class GestorGrupos implements IGestorGrupos{
    private static GestorGrupos gestor;
    private List<Grupo> listaDeGrupos = new ArrayList<>();
 
    
    private GestorGrupos() {
        this.leerArchivo();
    }
    
    public static GestorGrupos crear() {
        if (gestor == null)
            gestor = new GestorGrupos();
        return gestor;
}

    @Override
    public String nuevoGrupo(String nombre, String descripcion) {
        if(nombre!=null && descripcion!=null){
        if(!nombre.isEmpty() ){
            if(descripcion.isEmpty())
                descripcion = "Sin Descripcion";
            Grupo unGrupo = new Grupo(nombre, descripcion);
            if(!listaDeGrupos.contains(unGrupo)){
                listaDeGrupos.add(unGrupo);
                String resultado = this.escribirArchivo();
                if(resultado.equals(ESCRITURA_OK))
                   return EXITO;
                else if(resultado.equals(ESCRITURA_ERROR))
                   return resultado;
                else
                   return PROBLEMAS_ES;
            }else
                return GRUPOS_DUPLICADOS;
            }
        }
        return  ERROR_NOMBRE;
    }
        

    @Override
    public String modificarGrupo(Grupo grupo, String descripcion) {
        if(descripcion != null && grupo != null){
            if(descripcion.isEmpty())
                descripcion = "Sin Descripcion";
            grupo.asignarDescripcion(descripcion);
            String resultado = this.escribirArchivo();
            if(resultado.equals(ESCRITURA_OK))
               return EXITO;
            else if(resultado.equals(ESCRITURA_ERROR))
               return resultado;
            else
               return PROBLEMAS_ES;

        }
        return GRUPO_INEXISTENTE;
    }

    @Override
    public List<Grupo> verGrupos() {
        Collections.sort(listaDeGrupos);
        return listaDeGrupos;
    }

    @Override
    public Grupo verGrupo(String nombre) {
        for (Grupo unGrupo: listaDeGrupos){
            if(unGrupo.verNombre().equals(nombre))
                return unGrupo;
        }
        return null;
    }
    
        @Override
    public boolean existeEsteGrupo(Grupo grupo) {
        if(listaDeGrupos.contains(grupo)){
            return true;
        }else return false;
    }

    @Override
    public String borrarGrupo(Grupo grupo) {
        if(this.existeEsteGrupo(grupo)){
            if(!grupo.tieneMiebros()){
                this.listaDeGrupos.remove(grupo);
                String resultado = this.escribirArchivo();
                if(resultado.equals(ESCRITURA_OK))
                    return EXITO;
                else if(resultado.equals(ESCRITURA_ERROR))
                    return resultado;
                else
                    return PROBLEMAS_ES;
            }else 
                return GRUPO_CON_MIEMBROS;
            
        }else
            return GRUPO_INEXISTENTE;
    }

    @Override
    public List<Grupo> buscarGrupos(String nombre) {
      List<Grupo> coincidencia = new ArrayList<>();
        for(Grupo unGrupo: this.listaDeGrupos){
            if(unGrupo.verNombre().trim().toLowerCase().contains(nombre.trim().toLowerCase())){
                coincidencia.add(unGrupo);
            }
        }
        Collections.sort(coincidencia);
        return coincidencia;
    }

    @Override
    public String agregarMiembros(Grupo grupo, List<MiembroEnGrupo> miembros) {
        IGestorAutores gestorAutores = GestorAutores.crear();
        List<MiembroEnGrupo> listagrupo = new ArrayList<>();
        
        
        if(this.existeEsteGrupo(grupo)){
            for (MiembroEnGrupo miembroAux : miembros) {
                if (miembroAux.verRol() != null && miembroAux.verAutor() != null) {             
                    grupo.agregarMiembro(miembroAux.verAutor(), miembroAux.verRol());
                    listagrupo.add(new MiembroEnGrupo(miembroAux.verAutor(), grupo, miembroAux.verRol()));
                    gestorAutores.agregarGrupos(miembroAux.verAutor(), listagrupo);
                }else
                    return MIEMBROS_INEXISTENTES;
            }
            
            String resultado = actualizarGrupos();
            if(resultado.equals(ESCRITURA_OK))
                return EXITO_MIEMBROS;
            else
                return resultado;
            
        }else
            return GRUPO_INEXISTENTE;
        
    }

    @Override
    public String quitarMiembros(Grupo grupo, List<MiembroEnGrupo> miembros) {
        IGestorAutores gestorAutores = GestorAutores.crear();
        List<MiembroEnGrupo> listagrupo = new ArrayList<>();
        
        
        if(this.existeEsteGrupo(grupo)){
            for (MiembroEnGrupo miembroAux : miembros) {
                if (miembroAux.verRol() != null && miembroAux.verAutor() != null) {             
                    grupo.quitarMiembro(miembroAux.verAutor());
                    listagrupo.add(new MiembroEnGrupo(miembroAux.verAutor(), grupo, miembroAux.verRol()));
                    gestorAutores.quitarGrupos(miembroAux.verAutor(), listagrupo);
                }else
                    return MIEMBROS_INEXISTENTES;
            }
            
            String resultado = actualizarGrupos();
            if(resultado.equals(ESCRITURA_OK))
                return EXITO_MIEMBROS;
            else
                return resultado;
            
        }else
            return GRUPO_INEXISTENTE;
    }

    @Override
    public String actualizarGrupos() {
        String resultado = this.escribirArchivo();
        if(resultado.equals(ESCRITURA_OK))
           return resultado;
        else if(resultado.equals(ESCRITURA_ERROR))
           return resultado;
        else
           return PROBLEMAS_ES;

    }

    @Override
    public void mostrar(Comparator<Grupo> cmp) {
        if(!this.listaDeGrupos.isEmpty()){
            Collections.sort(listaDeGrupos, cmp);
            for(Grupo grupo : listaDeGrupos)
                grupo.mostrar();
            
        }
        else
            System.out.println("No hay ningun Grupo actualmente");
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
                Collections.sort(listaDeGrupos); /*ordeno la lista de manera alfabetica 
                                              antes de agregar los Grupos al archivo, por si la lista ha 
                                              sido ordana por otro criterio anteriomente */
                
                for(Grupo grupo : listaDeGrupos){                   
                    String cadena = grupo.verNombre();
                    cadena +=  SEPARADOR + grupo.verDescripcion();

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
                    String[] vectorGrupos = cadena.split(Character.toString(SEPARADOR));
                    String nombre = vectorGrupos[0];
                    String descripcion = vectorGrupos[1];
                    Grupo g = new Grupo(nombre, descripcion);
                    this.listaDeGrupos.add(g);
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