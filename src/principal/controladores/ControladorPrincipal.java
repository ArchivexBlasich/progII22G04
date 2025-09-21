/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package principal.controladores;

import autores.modelos.Alumno;
import autores.modelos.Cargo;
import autores.modelos.GestorAutores;
import autores.modelos.Profesor;
import grupos.modelos.GestorGrupos;
import grupos.modelos.MiembroEnGrupo;
import grupos.modelos.Rol;
import idiomas.modelos.GestorIdiomas;
import interfaces.IGestorIdiomas;
import idiomas.modelos.Idioma;
import interfaces.IGestorAutores;
import interfaces.IGestorGrupos;
import interfaces.IGestorLugares;
import interfaces.IGestorPalabrasClaves;
import interfaces.IGestorPublicaciones;
import interfaces.IGestorTipos;
import java.time.LocalDate;
import lugares.modelos.GestorLugares;

import lugares.modelos.Lugar;
import palabrasclaves.modelos.GestorPalabrasClaves;
import palabrasclaves.modelos.PalabraClave;
import publicaciones.modelos.GestorPublicaciones;
import publicaciones.modelos.Publicacion;
import tipos.modelos.GestorTipos;
import tipos.modelos.OrdAlfabNombre;
import tipos.modelos.OrdAlfabNombreInv;

/**
 *
 * @author Mariana
 */
public class ControladorPrincipal {
    public static void main(String[] args) {
//        IGestorIdiomas GestorDeIdioma= GestorIdiomas.crear();
//        IGestorGrupos GestorDeGrupos= GestorGrupos.crear();
//        IGestorPalabrasClaves GestorDePalabrasClaves= GestorPalabrasClaves.crear();
//        IGestorTipos GestorDeTipos= GestorTipos.crear();
//        IGestorLugares GestorDeLugares= GestorLugares.crear();
//        IGestorAutores GestorDeAutores = GestorAutores.crear();
//
//   
////        IGestorTipos GestorDeTipos = GestorTipos.crear(); 
//        System.out.println(GestorDeTipos.nuevoTipo("Tipo 1"));
//        System.out.println(GestorDeTipos.nuevoTipo("Tipo 1"));
//        System.out.println(GestorDeTipos.nuevoTipo("Tipo 2"));
//        System.out.println(GestorDeTipos.nuevoTipo("Tipo 3"));
//        System.out.println(GestorDeTipos.nuevoTipo("Tipo 4"));
//        System.out.println(GestorDeTipos.nuevoTipo("Tipo 5"));
//        System.out.println(GestorDeTipos.verTipo("Tipo 1"));
//        System.out.println("Lista de Tipos: ");
//        GestorDeTipos.mostrar(new OrdAlfabNombre());
//        System.out.println("----------\n");
//        GestorDeTipos.mostrar(new OrdAlfabNombreInv());
//        System.out.println("\n\n");
//        
//        
//        
////        IGestorPalabrasClaves GestorDePalabrasClaves = GestorPalabrasClaves.crear();
//        System.out.println(GestorDePalabrasClaves.nuevaPalabraClave("redes 1"));
//        System.out.println(GestorDePalabrasClaves.nuevaPalabraClave("redes 1"));
//        System.out.println(GestorDePalabrasClaves.nuevaPalabraClave("redes 2"));
//        System.out.println(GestorDePalabrasClaves.nuevaPalabraClave("Microcontroldores 1"));
//        System.out.println(GestorDePalabrasClaves.nuevaPalabraClave("Microcontroldores 2"));
//        System.out.println(GestorDePalabrasClaves.nuevaPalabraClave("Java 15"));
//        System.out.println(GestorDePalabrasClaves.nuevaPalabraClave("Git"));
//        System.out.println(GestorDePalabrasClaves.nuevaPalabraClave(""));
//        System.out.println(GestorDePalabrasClaves.verPalabraClave("redes 1"));
//        System.out.println("Lista Palabras Claves: ");
//        for(PalabraClave keyWord : GestorDePalabrasClaves.verPalabrasClaves()){
//            System.out.println("    -" + keyWord);
//        }
//        System.out.println("Busqueda palabras claves: ");
//        for(PalabraClave keyWord : GestorDePalabrasClaves.buscarPalabrasClaves("redes")){
//            System.out.println("    -" + keyWord);
//        }
//        System.out.println(GestorDePalabrasClaves.borrarPalabraClave(GestorDePalabrasClaves.verPalabraClave("redes 2")));
//        
//       
//        System.out.println("\n");
//        
//        
////        IGestorLugares GestorDeLugares = GestorLugares.crear();
//        System.out.println(GestorDeLugares.nuevoLugar("Lugar 1"));
//        System.out.println(GestorDeLugares.nuevoLugar("Lugar 1"));
//        System.out.println(GestorDeLugares.nuevoLugar("Lugar 2"));
//        System.out.println(GestorDeLugares.nuevoLugar("Lugar 3"));
//        System.out.println(GestorDeLugares.nuevoLugar("Lugar 4"));
//        System.out.println(GestorDeLugares.nuevoLugar(null));
//        System.out.println(GestorDeLugares.verLugar("Lugar 1"));
//        System.out.println(GestorDeLugares.verLugar("Lugar 5"));
//        System.out.println("Lista Lugares");
//        for(Lugar unLugar : GestorDeLugares.verLugares()){
//            System.out.println("    -" + unLugar);
//        }
//        System.out.println("\n");
//        
//        
//
//        System.out.println(GestorDeIdioma.nuevoIdioma("Ingles 1"));
//        System.out.println(GestorDeIdioma.nuevoIdioma("Ingles 1"));
//        System.out.println(GestorDeIdioma.nuevoIdioma("Ingles 2"));
//        System.out.println(GestorDeIdioma.nuevoIdioma("Español"));
//        System.out.println(GestorDeIdioma.nuevoIdioma("Frances"));
//        System.out.println(GestorDeIdioma.nuevoIdioma("Italiano"));
//        
//        System.out.println(GestorDeIdioma.verIdioma("Idioma1"));
//        System.out.println("Lista de idiomas: ");
//        for(Idioma unIdioma : GestorDeIdioma.verIdiomas()){
//            System.out.println("    -" + unIdioma);
//        }
//        System.out.println("Busqueda Idiomas: ");
//        for(Idioma idioma : GestorDeIdioma.buscarIdiomas("ingles")){
//            System.out.println("    -" + idioma);
//        }
//        System.out.println(GestorDeIdioma.borrarIdioma(GestorDeIdioma.verIdioma("Frances")));
//        
//        System.out.println("\n");
//        
//
//        System.out.println(GestorDeGrupos.nuevoGrupo("Grupo 1", "Descripcion 1"));
//        System.out.println(GestorDeGrupos.nuevoGrupo("Grupo 2", "Descripcion 2"));
//        System.out.println(GestorDeGrupos.nuevoGrupo("Grupo 3", "Descripcion 3"));
//        System.out.println(GestorDeGrupos.nuevoGrupo("Grupo 4", "Descripcion 4"));
//        System.out.println(GestorDeGrupos.nuevoGrupo("Grupo 5", "Descripcion 5"));
//        GestorDeGrupos.verGrupo("Grupo 1").mostrar();
////        System.out.println(GestorDeGrupos.verGrupo("Grupo10"));
////        System.out.println(GestorDeGrupos.existeEsteGrupo(GestorDeGrupos.verGrupo("Grupo10")));
//        System.out.println("\n");
//        
////        IGestorAutores GestorDeAutores = GestorAutores.crear();
//        System.out.println(GestorDeAutores.nuevoAutor(10, "Apellido10", "Nombre10", Cargo.TITULAR, "Clave10", "Clave10"));
//        System.out.println(GestorDeAutores.nuevoAutor(10, "Apellido999", "Nombre999", Cargo.JTP, "Clave99", "Clave99"));
//        System.out.println(GestorDeAutores.nuevoAutor(20, "Apellido20", "Nombre20", Cargo.ADG, "Clave20", "Clave20"));
//        System.out.println(GestorDeAutores.nuevoAutor(1, "Apellido1", "Nombre1", "1", "Clave1","Clave1"));
//        System.out.println(GestorDeAutores.nuevoAutor(1, "Apellido99", "Nombre99","99", "Clave00","Clave00"));
//        System.out.println(GestorDeAutores.nuevoAutor(2, "Apellido2", "Nombre2","2", "Clave2","Clave2"));
//        System.out.println(GestorDeAutores.modificarAutor(GestorDeAutores.verAutor(10), "Apellido11", "Nombre11", Cargo.JTP, "Clave11", "Clave11"));
//        GestorDeAutores.verAutor(10).mostrar();
//        System.out.println(GestorDeAutores.modificarAutor(GestorDeAutores.verAutor(1),"Apellido0", "Nombre0", "9", "Clave0","Clave0"));
//        GestorDeAutores.verAutor(1).mostrar();
//        System.out.println(GestorDeAutores.existeEsteAutor(GestorDeAutores.verAutor(1)));
//        System.out.println(GestorDeAutores.existeEsteAutor(GestorDeAutores.verAutor(7)));
//        System.out.println("Lista Profesores: ");
//        for(Profesor unProfesor : GestorDeAutores.verProfesores()){
//            unProfesor.mostrar();
//        }
//        System.out.println("Lista Alumnos: ");
//        for(Alumno unAlumno : GestorDeAutores.verAlumnos()){
//            unAlumno.mostrar();
//        }
//        System.out.println("\n----"); 
//        GestorDeAutores.verAutor(20).mostrar();
//        System.out.println("\n\n");
//    
//        IGestorPublicaciones GestorDePublicaciones= GestorPublicaciones.crear();
//        System.out.println(GestorDePublicaciones.nuevaPublicacion("Titulo 1" ,new MiembroEnGrupo(GestorDeAutores.verAutor(20), GestorDeGrupos.verGrupo("Grupo 1"), Rol.ADMINISTRADOR),LocalDate.of(2021, 8, 24), GestorDeTipos.verTipo("Tipo 1"), GestorDeIdioma.verIdioma("Ingles 1"), GestorDeLugares.verLugar("Lugar 1"),GestorDePalabrasClaves.buscarPalabrasClaves("redes"), "Enlace 1", "Resumen 1"));
//        System.out.println(GestorDePublicaciones.nuevaPublicacion("Titulo 1" ,new MiembroEnGrupo(GestorDeAutores.verAutor(1), GestorDeGrupos.verGrupo("Grupo 2"), Rol.COLABORADOR),LocalDate.of(2022, 3, 12), GestorDeTipos.verTipo("Tipo 1"), GestorDeIdioma.verIdioma("Ingles 2"), GestorDeLugares.verLugar("Lugar 1"),GestorDePalabrasClaves.buscarPalabrasClaves("git"), "Enlace 2", "Resumen 2"));
//        System.out.println(GestorDePublicaciones.nuevaPublicacion("Titulo 2" ,new MiembroEnGrupo(GestorDeAutores.verAutor(2), GestorDeGrupos.verGrupo("Grupo 3"), Rol.COLABORADOR),LocalDate.of(2019, 9, 30), GestorDeTipos.verTipo("Tipo 2"), GestorDeIdioma.verIdioma("Español"), GestorDeLugares.verLugar("Lugar 2"),GestorDePalabrasClaves.buscarPalabrasClaves("micro"), "Enlace 3", "Resumen 3"));
//        System.out.println(GestorDePublicaciones.nuevaPublicacion("Titulo 3" ,new MiembroEnGrupo(GestorDeAutores.verAutor(1), GestorDeGrupos.verGrupo("Grupo 4"), Rol.COLABORADOR),LocalDate.of(2019, 10, 25), GestorDeTipos.verTipo("Tipo 3"), GestorDeIdioma.verIdioma("Español"), GestorDeLugares.verLugar("Lugar 3"),GestorDePalabrasClaves.buscarPalabrasClaves("Java"), "Enlace 4", "Resumen 4"));     
//        System.out.println(GestorDePublicaciones.nuevaPublicacion("Titulo 4" ,new MiembroEnGrupo(GestorDeAutores.verAutor(20), GestorDeGrupos.verGrupo("Grupo 5"), Rol.COLABORADOR),LocalDate.of(2021, 2, 19), GestorDeTipos.verTipo("Tipo 4"), GestorDeIdioma.verIdioma("Italiano"), GestorDeLugares.verLugar("Lugar 4"),GestorDePalabrasClaves.buscarPalabrasClaves("Git"), "Enlace 5", "Resumen 5"));
//
//        System.out.println();
//
//        if(GestorDePublicaciones.verPublicacion("Titulo 1") != null){
//            GestorDePublicaciones.verPublicacion("Titulo 1").mostrar();
//            System.out.println();
//        }
//        if(GestorDePublicaciones.verPublicacion("Titulo 2") != null){
//            GestorDePublicaciones.verPublicacion("Titulo 2").mostrar();
//            System.out.println();
//        }
//        if(GestorDePublicaciones.verPublicacion("Titulo 3") != null){
//            GestorDePublicaciones.verPublicacion("Titulo 3").mostrar();
//            System.out.println();
//        }
//        if(GestorDePublicaciones.verPublicacion("Titulo 4") != null){
//            GestorDePublicaciones.verPublicacion("Titulo 4").mostrar();
//            System.out.println("");
//        }
//        
//        System.out.println("Modificar Publicacion: \n");
//        
//        GestorDePublicaciones.modificarPublicacion(GestorDePublicaciones.verPublicacion("Titulo 2"),new MiembroEnGrupo(GestorDeAutores.verAutor(1), GestorDeGrupos.verGrupo("Grupo 2"), Rol.COLABORADOR),LocalDate.of(2022, 3, 12), GestorDeTipos.verTipo("Tipo 1"), GestorDeIdioma.verIdioma("Ingles 2"), GestorDeLugares.verLugar("Lugar 1"),GestorDePalabrasClaves.buscarPalabrasClaves("git"), "Enlace 2", "Resumen 2");
//        GestorDePublicaciones.verPublicacion("Titulo 2").mostrar();
//        System.out.println(GestorDePublicaciones.hayPublicacionesConEstaPalabraClave(GestorDePalabrasClaves.verPalabraClave("Git")));
//        System.out.println(GestorDePublicaciones.hayPublicacionesConEstaPalabraClave(GestorDePalabrasClaves.verPalabraClave("C++")));
//        System.out.println(GestorDePublicaciones.hayPublicacionesConEsteLugar(GestorDeLugares.verLugar("Lugar 1")));
//        System.out.println(GestorDePublicaciones.hayPublicacionesConEsteLugar(GestorDeLugares.verLugar("Unversidad")));
//        System.out.println(GestorDePublicaciones.hayPublicacionesConEsteAutor(GestorDeAutores.verAutor(1)));
//        System.out.println(GestorDePublicaciones.hayPublicacionesConEsteAutor(GestorDeAutores.verAutor(999)));
//        System.out.println(GestorDePublicaciones.existeEstaPublicacion(GestorDePublicaciones.verPublicacion("Titulo 1")));
//        System.out.println(GestorDePublicaciones.existeEstaPublicacion(GestorDePublicaciones.verPublicacion("Ti­tulo 20")));
//        System.out.println("\n\n");
//        
//        
//        
//        System.out.println("Lista Publicaciones");
//        for(Publicacion publicacion : GestorDePublicaciones.verPublicaciones()){
//            System.out.println("    -" + publicacion.verTitulo());
//        }
//        System.out.println("Borrar Publicacion: ");
//        System.out.println(GestorDePublicaciones.borrarPublicacion(GestorDePublicaciones.verPublicacion("Titulo 4")));
//        System.out.println(GestorDePublicaciones.borrarPublicacion(GestorDePublicaciones.verPublicacion("Titulo 77")));
//        System.out.println("Lista Publicaciones: ");
//        for(Publicacion publicacion : GestorDePublicaciones.verPublicaciones()){
//            System.out.println("   -" + publicacion.verTitulo());
//        }
//        
//        System.out.println("Buscar Publicaciones: ");
//        for(Publicacion publicacion : GestorDePublicaciones.buscarPublicaciones("Titulo")){
//            System.out.println("   -" + publicacion.verTitulo());
//        }
//        
//        
//        
//        System.out.println("\n\n");
//        
//        
//        // Prueba de los metodos borrar De palabra clave e idioma
//    
//        System.out.println(GestorDePalabrasClaves.borrarPalabraClave(GestorDePalabrasClaves.verPalabraClave("redes 1")));
//        
//        System.out.println("Lista Palabras Claves(despues de eliminar redes 2): ");
//        for(PalabraClave keyWord : GestorDePalabrasClaves.verPalabrasClaves()){
//            System.out.println("    -" + keyWord);
//        }
//        
//        System.out.println();
//        
//        System.out.println(GestorDeIdioma.borrarIdioma(GestorDeIdioma.verIdioma("Ingles 1")));
//        System.out.println("Lista Idiomas(despues de eliminar Frances): ");
//        for(Idioma idioma : GestorDeIdioma.verIdiomas()){
//            System.out.println("    -" + idioma);
//        }
//        
//        System.out.println();
//        
//        
//        System.out.println(GestorDeTipos.borrarTipo(GestorDeTipos.verTipo("Tipo 5")));
//        
//        System.out.println("Lista Tipos de publicacion (despues de eliminar Tipo 5): ");
//        GestorDeTipos.mostrar(new OrdAlfabNombre());
//        
//        System.out.println();
//        

  }
}