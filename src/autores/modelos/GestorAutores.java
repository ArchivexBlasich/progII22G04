
package autores.modelos;

import grupos.modelos.GestorGrupos;
import grupos.modelos.Grupo;
import grupos.modelos.MiembroEnGrupo;
import grupos.modelos.Rol;
import interfaces.IGestorAutores;
import interfaces.IGestorGrupos;
import static interfaces.IGestorGrupos.ESCRITURA_ERROR;
import static interfaces.IGestorGrupos.ESCRITURA_OK;
import interfaces.IGestorPublicaciones;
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


public class GestorAutores implements IGestorAutores{
    private static GestorAutores gestor;
    private List<Autor> listaAutores = new ArrayList<>();
   
    
    private GestorAutores(){
        this.leerArchivo_Profesor();
        this.leerArchivo_Alumno();
    }
    
    public static GestorAutores crear(){
        if(gestor == null)
            gestor = new GestorAutores();
        
        return gestor;
    }

    public String nuevoAutor(int dni, String apellidos, String nombres, Cargo cargo, String clave, String claveRepetida){
        if(dni > 0){
            if(apellidos != null && !apellidos.isEmpty()){
                if(nombres != null && !nombres.isEmpty()){
                    if(cargo != null){
                        if(clave!=null && claveRepetida!=null && !clave.isEmpty() && !claveRepetida.isEmpty() && clave.equals(claveRepetida)){
                                Autor nuevoProfesor = new Profesor(dni, apellidos, nombres, clave, cargo);
                                if(!this.listaAutores.contains(nuevoProfesor)){
                                    this.listaAutores.add(nuevoProfesor);
                                    String resultado = this.escribirArchivo_Profesor();
                                    if(resultado.equals(ESCRITURA_OK))
                                        return EXITO;
                                    else if(resultado.equals(ESCRITURA_ERROR))
                                        return ESCRITURA_PROFESORES_ERROR;
                                    else
                                        return PROBLEMAS_ES;
                                }else
                                    return PROFESORES_DUPLICADOS;
                        }
                        else
                            return ERROR_CLAVES;
                    }else
                        return ERROR_CARGO;
                }else
                    return ERROR_NOMBRES;
            }else 
                return ERROR_APELLIDOS;
        }else
            return ERROR_DNI;
    }


    public String nuevoAutor(int dni, String apellidos, String nombres, String cx, String clave, String claveRepetida){
        if(dni > 0){
            if(apellidos != null && !apellidos.isEmpty()){
                if(nombres != null && !nombres.isEmpty()){
                    if(cx != null && !cx.isEmpty()){
                        if(clave!=null && claveRepetida!=null && !clave.isEmpty() && !claveRepetida.isEmpty() && clave.equals(claveRepetida)){
                                Autor nuevoAlumno = new Alumno(dni, apellidos, nombres, clave, cx);
                                if(!this.listaAutores.contains(nuevoAlumno)){
                                    this.listaAutores.add(nuevoAlumno);
                                    String resultado = this.escribirArchivo_Alumno();
                                    if(resultado.equals(ESCRITURA_OK))
                                        return EXITO;
                                    else if(resultado.equals(ESCRITURA_ERROR))
                                        return ESCRITURA_ALUMNOS_ERROR;
                                    else
                                        return PROBLEMAS_ES;
                                }else
                                    return ALUMNOS_DUPLICADOS ;
                        }
                        else
                            return ERROR_CLAVES;
                    }else
                        return ERROR_CX;
                }else
                    return ERROR_NOMBRES;
            }else 
                return ERROR_APELLIDOS;
        }else
            return ERROR_DNI; 
    }  
    
    @Override
    public String modificarAutor(Autor autor, String apellidos, String nombres, Cargo cargo, String clave, String claveRepetida){
            if(apellidos != null && !apellidos.isEmpty()){
                if(nombres != null && !nombres.isEmpty()){
                    if(cargo != null){
                        if(clave!=null && claveRepetida!=null && !clave.isEmpty() && !claveRepetida.isEmpty() && clave.equals(claveRepetida)){
                            if(listaAutores.contains(autor)){                        
                                int posicion = listaAutores.indexOf(autor);
                                Profesor profesorModificado = (Profesor)autor;
                                profesorModificado.asignarApellidos(apellidos);
                                profesorModificado.asignarNombres(nombres);
                                profesorModificado.asignarCargo(cargo);
                                profesorModificado.asignarClave(clave);
                                this.listaAutores.remove(autor);
                                this.listaAutores.add(posicion, profesorModificado);
                                String resultado = this.escribirArchivo_Profesor();
                                switch (resultado)
                                {
                                    case ESCRITURA_OK:
                                        return EXITO;
                                    case ESCRITURA_ERROR:
                                        return ESCRITURA_PROFESORES_ERROR;                              
                                    default:
                                        return PROBLEMAS_ES;
                                }
                            }else
                                return PROFESOR_INEXISTENTE;
                        }
                        else
                            return ERROR_CLAVES;
                    }else
                        return ERROR_CARGO;
                }else
                    return ERROR_NOMBRES;
            }else 
                return ERROR_APELLIDOS;        
    }


    
    public String modificarAutor(Autor autor, String apellidos, String nombres, String cx, String clave, String claveRepetida){
            if(apellidos != null && !apellidos.isEmpty()){
                if(nombres != null && !nombres.isEmpty()){
                    if(cx != null && !cx.isEmpty()){
                        if(clave!=null && claveRepetida!=null && !clave.isEmpty() && !claveRepetida.isEmpty() && clave.equals(claveRepetida)){
                            if(listaAutores.contains(autor)){
                                    Alumno alumnoModificado = new Alumno(autor.verDni(), apellidos, nombres, clave, cx);
                                    int posicion = listaAutores.indexOf(autor);
                                    this.listaAutores.remove(autor);
                                    if(!this.listaAutores.contains(alumnoModificado)){
                                        
                                        this.listaAutores.add(posicion, alumnoModificado);
                                        String resultado = this.escribirArchivo_Alumno();
                                        switch (resultado)
                                        {
                                            case ESCRITURA_OK:
                                                return EXITO;
                                            case ESCRITURA_ERROR:
                                                return ESCRITURA_ALUMNOS_ERROR;
                                            default:
                                                return PROBLEMAS_ES;
                                        }
                                    }else{
                                        this.listaAutores.add(posicion,autor);
                                        return ALUMNOS_DUPLICADOS ;
                                    }


//                                    String resultado = this.escribirArchivo_Alumno();
//                                    if(resultado.equals(ESCRITURA_OK))
//                                        return EXITO;
//                                    else if(resultado.equals(ESCRITURA_ERROR))
//                                        return ESCRITURA_ALUMNOS_ERROR;
//                                    else
//                                        return PROBLEMAS_ES;                                     
                                
                            }else
                                return ALUMNO_INEXISTENTE;
                        }
                        else
                            return ERROR_CLAVES;
                    }else
                        return ERROR_CX;
                }else
                    return ERROR_NOMBRES;
            }else 
                return ERROR_APELLIDOS;
    } 
    

    
    
    public boolean existeEsteAutor(Autor autor){
        if(listaAutores.contains(autor))
            return true;
        else
            return false;
    }

    
    public List<Autor> verAutores(){
        Collections.sort(listaAutores);
        return listaAutores;
    }
    
    public List<Profesor> verProfesores(){
        List<Profesor> listaProfesores = new ArrayList<>();
        for(Autor unAutor : listaAutores){
            if(unAutor instanceof Profesor)
                listaProfesores.add((Profesor)unAutor);
        }
        Collections.sort(listaProfesores);
        return listaProfesores;
    }
    
    public List<Alumno> verAlumnos(){
        List<Alumno> listaAlumnos = new ArrayList<>();
        for(Autor unAutor : listaAutores){
            if (unAutor instanceof Alumno)
                listaAlumnos.add((Alumno)unAutor);           
        }
        Collections.sort(listaAlumnos);
        return listaAlumnos;
    }
    
    public Autor verAutor(int dni){
        for(Autor unAutor : listaAutores){
            if(unAutor.verDni() == dni)
                return unAutor;
        }
        
        return null;
    }

    @Override
    public String borrarAutor(Autor autor) {
        IGestorPublicaciones GestorDePublicaciones= GestorPublicaciones.crear();
        if(this.existeEsteAutor(autor)){
            if(!GestorDePublicaciones.hayPublicacionesConEsteAutor(autor)){
                listaAutores.remove(autor);
                String resultado;
                if(autor instanceof Profesor){
                    resultado = this.escribirArchivo_Profesor();
                    if(resultado.equals(ESCRITURA_ERROR))
                        return ESCRITURA_PROFESORES_ERROR;
                }
                else{
                    resultado = this.escribirArchivo_Alumno();
                    if(resultado.equals(ESCRITURA_ERROR))
                        return ESCRITURA_ALUMNOS_ERROR;
                }
                
                if(resultado.equals(ESCRITURA_OK))
                    return EXITO;
                else
                    return PROBLEMAS_ES;
                
            }else
                return PUBLICACION_CON_AUTOR;
        }else
            return AUTOR_INEXISTENTE;
    }

    @Override
    public List<Profesor> buscarProfesores(String apellidos) {
        List<Profesor> coincidenciaProfe= new ArrayList<>();
        for(Autor unAutor: this.listaAutores){
            if(unAutor instanceof Profesor){
                Profesor unProfesor= (Profesor)unAutor;
                if(unProfesor.verApellidos().trim().toLowerCase().contains(apellidos.trim().toLowerCase())){
                    coincidenciaProfe.add(unProfesor);
                }
            }
        }
        Collections.sort(coincidenciaProfe);
        return coincidenciaProfe;
    }

    @Override
    public List<Alumno> buscarAlumnos(String apellidos) {
         List<Alumno> coincidenciaAlumno= new ArrayList<>();
        for(Autor unAutor: this.listaAutores){
            if(unAutor instanceof Alumno){
                Alumno unAlumno= (Alumno)unAutor;
                if(unAlumno.verApellidos().trim().toLowerCase().contains(apellidos.trim().toLowerCase())){
                    coincidenciaAlumno.add(unAlumno);
                }
            }
        }
        Collections.sort(coincidenciaAlumno);
        return coincidenciaAlumno;
    }

    @Override
    public boolean hayAutoresConEsteGrupo(Grupo grupo) {
        for(Autor unAutor : this.listaAutores){
            for(MiembroEnGrupo unMiembro: unAutor.verGrupos()){
                if (unMiembro.verGrupo().equals(grupo)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public String agregarGrupos(Autor autor, List<MiembroEnGrupo> grupos) {
        if(this.existeEsteAutor(autor)){
            for (MiembroEnGrupo miembroAux : grupos) {
                if (miembroAux.verRol() != null && miembroAux.verGrupo()!= null) {             
                    autor.agregarGrupo(miembroAux.verGrupo(), miembroAux.verRol());
                }else
                    return GRUPOS_INEXISTENTES;
            }
            
            String resultado;
            if(autor instanceof Profesor){
                resultado = this.escribirArchivo_Profesor();
                if(resultado.equals(ESCRITURA_OK))
                    return EXITO_GRUPOS;
                else
                    return ESCRITURA_ERROR;
            }else{
                resultado = this.escribirArchivo_Alumno();
                if(resultado.equals(ESCRITURA_OK))
                    return EXITO_GRUPOS;
                else
                    return ESCRITURA_ERROR;
            }
            
        }else
            return AUTOR_INEXISTENTE;        
    }

    @Override
    public String quitarGrupos(Autor autor, List<MiembroEnGrupo> grupos){
        if(this.existeEsteAutor(autor)){
            for (MiembroEnGrupo miembroAux : grupos){
                if (miembroAux.verRol() != null && miembroAux.verGrupo() != null) {             
                    autor.quitarGrupo(miembroAux.verGrupo());
                }else
                    return GRUPOS_INEXISTENTES;
            }
            
            String resultado;
            if(autor instanceof Profesor){
                resultado = this.escribirArchivo_Profesor();
                if(resultado.equals(ESCRITURA_OK))
                    return EXITO_GRUPOS;
                else
                    return ESCRITURA_ERROR;
            }else{
                resultado = this.escribirArchivo_Alumno();
                if(resultado.equals(ESCRITURA_OK))
                    return EXITO_GRUPOS;
                else
                    return ESCRITURA_ERROR;
            }            
            
            
        }else
            return AUTOR_INEXISTENTE;
    }

    @Override
    public void mostrar(Comparator<Autor> cmp) {
        if(!this.listaAutores.isEmpty()){
            Collections.sort(listaAutores, cmp);
            for(Autor autor : listaAutores)
                autor.mostrar();
        }
        else
            System.out.println("No hay ningun Autor actualmente");            
    }

    @Override
    public void mostrarAlumnos(Comparator<Alumno> cmp) {
        List<Alumno> listaAlumno = this.verAlumnos();
        
        if(!listaAlumno.isEmpty()){
            Collections.sort(listaAlumno, cmp);
            for(Alumno alumno : listaAlumno)
                alumno.mostrar();
        }
        else
            System.out.println("No hay ningun Alumno actualmente");        
    }
       

    @Override
    public void mostrarProfesores(Comparator<Profesor> cmp) {
        List<Profesor> listaProfesores = this.verProfesores();
        
        if(!listaProfesores.isEmpty()){
            Collections.sort(listaProfesores, cmp);
            for(Profesor profesor : listaProfesores)
                profesor.mostrar();
        }
        else
            System.out.println("No hay ningun Profesor actualmente");        
    }
    
    
    
    
    
    
    
    
    private File obtenerArchivo_alumnos(){
        File file = new File(NOMBRE_ARCHIVO_ALUMNOS);
        try{
            if (!file.exists())
                file.createNewFile();
            return file;

        }
        catch(IOException e){
            return null;
        }
    }
    
    private File obtenerArchivo_profesores(){
        File file = new File(NOMBRE_ARCHIVO_PROFESORES);
        try{
            if (!file.exists())
                file.createNewFile();
            return file;

        }
        catch(IOException e){
            return null;
        }
    }
    
    
    private String escribirArchivo_Profesor(){

        File fileP = this.obtenerArchivo_profesores();      
        if(fileP != null){
            try{
                FileWriter fwP = new FileWriter(fileP);
                BufferedWriter bwP = new BufferedWriter(fwP);
                Collections.sort(listaAutores); /*ordeno la lista de manera alfabetica 
                                              antes de agregar los Tipos al archivo, por si la lista ha 
                                              sido ordana por otro criterio anteriomente */
                
                for(Autor autor : this.listaAutores){ 
                    String cadena;
                    if (autor instanceof Profesor){
                        cadena = Integer.toString(autor.verDni());
                        cadena += SEPARADOR + autor.verApellidos();
                        cadena += SEPARADOR + autor.verNombres();
                        cadena += SEPARADOR + ((Profesor) autor).verCargo().verNombre();                        
                        cadena += SEPARADOR + autor.verClave();
                        
                        for(MiembroEnGrupo unProfesor : autor.verGrupos()){
                            cadena += SEPARADOR + unProfesor.verGrupo().verNombre();
                            cadena += SEPARADOR + unProfesor.verRol().verNombre();
                        }
                        
                        bwP.write(cadena);
                        bwP.newLine();

                    }

                }
                
                bwP.close();
                
                return ESCRITURA_OK;
            }
            catch(IOException ioe){
                return ESCRITURA_ERROR;
            }
        }
        else
            return CREACION_PROFESORES_ERROR;
    }
    
    private String escribirArchivo_Alumno(){
        File fileA = this.obtenerArchivo_alumnos();    
        if(fileA != null){
            try{
                FileWriter fwA = new FileWriter(fileA);
                BufferedWriter bwA = new BufferedWriter(fwA);
                Collections.sort(listaAutores); /*ordeno la lista de manera alfabetica 
                                              antes de agregar los Tipos al archivo, por si la lista ha 
                                              sido ordana por otro criterio anteriomente */
                
                for(Autor autor : this.listaAutores){ 
                    String cadena;
                    if(autor instanceof Alumno){
                        cadena = Integer.toString(autor.verDni());
                        cadena += SEPARADOR + autor.verApellidos();
                        cadena += SEPARADOR + autor.verNombres();
                        cadena += SEPARADOR + ((Alumno) autor).verCx();
                        cadena += SEPARADOR + autor.verClave();
                        
                        for(MiembroEnGrupo unAlumno : autor.verGrupos()){
                            cadena += SEPARADOR + unAlumno.verGrupo().verNombre();
                            cadena += SEPARADOR + unAlumno.verRol().verNombre();
                        }
                        
                        bwA.write(cadena);
                        bwA.newLine();
                    }

                }
                
                bwA.close();

                return ESCRITURA_OK;
            }
            catch(IOException ioe){
                return ESCRITURA_ERROR;
            }
        }
        else
            return CREACION_ALUMNOS_ERROR;
    }    
    
    
    private String leerArchivo_Profesor(){
    File fileP = this.obtenerArchivo_profesores(); 
    if(fileP != null){
        try{
            FileReader frP = new FileReader(fileP);
            BufferedReader brP = new BufferedReader(frP);
            String cadena;
            try{             
                while((cadena = brP.readLine()) != null){
                    String[] vectorProfesores = cadena.split(Character.toString(SEPARADOR));
                    
                    int dni = Integer.parseInt(vectorProfesores[0]);
                    String apellidos = vectorProfesores[1];
                    String nombres = vectorProfesores[2];
                    String cargoStr = vectorProfesores[3];
                    
                    if(cargoStr.equals("Titular"))
                        cargoStr = "TITULAR";
                    else if(cargoStr.equals("Asociado"))
                        cargoStr = "ASOCIADO";
                    else if(cargoStr.equals("Adjunto"))
                        cargoStr = "ADJUNTO";
                    else if(cargoStr.equals("Jefe Trabajos Practicos"))
                        cargoStr = "JTP";
                    else if(cargoStr.equals("Ayudante docente graduado"))
                        cargoStr = "ADG";
                    
                    Cargo cargo = Cargo.valueOf(cargoStr);
                    
                    String clave = vectorProfesores[4];

                    Autor nuevoProfesor = new Profesor(dni, apellidos, nombres, clave, cargo);
                    this.listaAutores.add(nuevoProfesor);
                    
                    // Agrego los correspondiente miembros al profesor
                    
                    IGestorGrupos GestorDeGrupos = GestorGrupos.crear();
                    
                    for (int i = 5; i < vectorProfesores.length; i++)
                    {
                        String nombreGrupo = vectorProfesores[i];
                        i++;
                        String rolStr = vectorProfesores[i];
                        if(rolStr.equals("Administrador"))
                            rolStr = "ADMINISTRADOR";
                        else if(rolStr.equals("Colaborador"))
                            rolStr = "COLABORADOR";
                        
                        Rol rol = Rol.valueOf(rolStr);

                        Grupo grupo= GestorDeGrupos.verGrupo(nombreGrupo);
                        if(grupo != null){
                            nuevoProfesor.agregarGrupo(grupo, rol);
                        }
                    }
                    
                }

                brP.close();
                return LECTURA_PROFESORES_OK;
            }
            catch(IOException ioe){
                return LECTURA_PROFESORES_ERROR;
            }
        }
        catch(FileNotFoundException fnfe){
             return ARCHIVO_NO_ENCONTRADO;   
        }
    }
    else
        return CREACION_PROFESORES_ERROR;
    }    
    
    
    
    private String leerArchivo_Alumno(){
    File fileA = this.obtenerArchivo_alumnos();
    if(fileA != null){
        try{
            FileReader frA = new FileReader(fileA);
            BufferedReader brA = new BufferedReader(frA);
            String cadena;
            try{
                while((cadena = brA.readLine()) != null){
                    String[] vectorAlumnos = cadena.split(Character.toString(SEPARADOR));

                    int dni = Integer.parseInt(vectorAlumnos[0]);
                    String apellidos = vectorAlumnos[1];
                    String nombres = vectorAlumnos[2];
                    String cx = vectorAlumnos[3];
                    String clave = vectorAlumnos[4];

                    Autor nuevoAlumno = new Alumno(dni, apellidos, nombres, clave, cx);
                    this.listaAutores.add(nuevoAlumno);
                    
                    

                    // Agrego los correspondiente miembros al profesor
                    
                    IGestorGrupos GestorDeGrupos = GestorGrupos.crear();
                    
                    for (int i = 5; i < vectorAlumnos.length;i++)
                    {
                        String nombreGrupo = vectorAlumnos[i];
                        i++;
                        String rolStr = vectorAlumnos[i];
                        
                        if(rolStr.equals("Administrador"))
                            rolStr = "ADMINISTRADOR";
                        else if(rolStr.equals("Colaborador"))
                            rolStr = "COLABORADOR";
                        
                        Rol rol = Rol.valueOf(rolStr);

                        Grupo grupo= GestorDeGrupos.verGrupo(nombreGrupo);
                        if(grupo != null){
                            nuevoAlumno.agregarGrupo(grupo, rol);
                        }
                    }
                                               
                }              
                brA.close();
                return LECTURA_ALUMNOS_OK;
            }
            catch(IOException ioe){
                return LECTURA_ALUMNOS_ERROR;
            }
        }
        catch(FileNotFoundException fnfe){
             return ARCHIVO_NO_ENCONTRADO;   
        }
    }
    else
        return CREACION_ALUMNOS_ERROR;
    }    
    
}
    
    


