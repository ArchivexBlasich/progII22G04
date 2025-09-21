
package principal.controladores;

import autores.modelos.Cargo;
import autores.modelos.GestorAutores;
import grupos.modelos.GestorGrupos;
import grupos.modelos.MiembroEnGrupo;
import idiomas.modelos.GestorIdiomas;
import interfaces.IControladorPrincipal;
import interfaces.IGestorAutores;
import interfaces.IGestorGrupos;
import interfaces.IGestorIdiomas;
import interfaces.IGestorLugares;
import interfaces.IGestorPalabrasClaves;
import interfaces.IGestorPublicaciones;
import interfaces.IGestorTipos;
import lugares.modelos.GestorLugares;
import palabrasclaves.modelos.GestorPalabrasClaves;
import publicaciones.modelos.GestorPublicaciones;
import tipos.modelos.GestorTipos;
import grupos.modelos.Rol;
import java.time.LocalDate;


public class ControladorPrincipalParcial2 {
    public static void main(String[] args) {
//        
        IGestorIdiomas GestorDeIdioma= GestorIdiomas.crear();
        IGestorGrupos GestorDeGrupos= GestorGrupos.crear();
        IGestorPalabrasClaves GestorDePalabrasClaves= GestorPalabrasClaves.crear();
        IGestorTipos GestorDeTipos= GestorTipos.crear();
        IGestorLugares GestorDeLugares= GestorLugares.crear();
        IGestorAutores GestorDeAutores = GestorAutores.crear();
        
        //Lista De Idiomas
        GestorDeIdioma.nuevoIdioma("Ingles");
        GestorDeIdioma.nuevoIdioma("Aleman");
        GestorDeIdioma.nuevoIdioma("Chino");
        GestorDeIdioma.nuevoIdioma("Español");
        GestorDeIdioma.nuevoIdioma("Frances");
        GestorDeIdioma.nuevoIdioma("Italiano");
        
        //Lista De Lugares
        GestorDeLugares.nuevoLugar("Facultad");
        GestorDeLugares.nuevoLugar("Taller");
        GestorDeLugares.nuevoLugar("Congreso");

        // Lista De Palabras Claves
        GestorDePalabrasClaves.nuevaPalabraClave("redes");
        GestorDePalabrasClaves.nuevaPalabraClave("Transistores BC237");
        GestorDePalabrasClaves.nuevaPalabraClave("Diodo 1N4007");
        GestorDePalabrasClaves.nuevaPalabraClave("Microcontroldores");
        GestorDePalabrasClaves.nuevaPalabraClave("LM741");
        GestorDePalabrasClaves.nuevaPalabraClave("Java 15");
        GestorDePalabrasClaves.nuevaPalabraClave("Git");
        
        
        
        IGestorPublicaciones GestorDePublicaciones= GestorPublicaciones.crear();
        
        
        
//        
//        
//        System.out.println(GestorDeTipos.nuevoTipo("Libro"));
//        System.out.println(GestorDeTipos.nuevoTipo("Libro100"));
//        System.out.println(GestorDeTipos.nuevoTipo("Libro150"));
//        System.out.println(GestorDeTipos.nuevoTipo("Libro175"));
//        System.out.println(GestorDeTipos.nuevoTipo("Libro200"));
//        System.out.println(GestorDeTipos.nuevoTipo("Libro250"));
//        System.out.println(GestorDeTipos.nuevoTipo("Cuaderno"));
//        System.out.println(GestorDeTipos.nuevoTipo("Folleto"));
//        System.out.println(GestorDeTipos.nuevoTipo("Volante"));
//        System.out.println(GestorDeTipos.nuevoTipo("Cartel"));
//        System.out.println(GestorDeTipos.nuevoTipo("Boletin"));
//        System.out.println(GestorDeTipos.nuevoTipo("Gaceta"));
//        System.out.println(GestorDeTipos.nuevoTipo("Revista"));
//        System.out.println(GestorDeTipos.verTipo("Tipo 1"));
//        System.out.println("Lista de Tipos: ");
//        GestorDeTipos.mostrar(new OrdAlfabNombre());
//        System.out.println("----------\n");
//        GestorDeTipos.mostrar(new OrdAlfabNombreInv());
//        System.out.println("\n\n");
//        
//        
        // creo una publicacion para probar el metodo BorrarTipo()
//        System.out.println(GestorDePalabrasClaves.nuevaPalabraClave("redes 1"));
//        System.out.println(GestorDeLugares.nuevoLugar("Lugar 1"));
//        System.out.println(GestorDeIdioma.nuevoIdioma("Ingles"));
//        System.out.println(GestorDeGrupos.nuevoGrupo("Grupo 1", "Descripcion 1"));
//        System.out.println(GestorDeAutores.nuevoAutor(10, "Apellido10", "Nombre10", Cargo.TITULAR, "Clave10", "Clave10"));
//        System.out.println(GestorDePublicaciones.nuevaPublicacion("Titulo 1" ,new MiembroEnGrupo(GestorDeAutores.verAutor(10), GestorDeGrupos.verGrupo("Grupo 1"), Rol.ADMINISTRADOR),LocalDate.of(2021, 8, 24), GestorDeTipos.verTipo("Tipo 1"), GestorDeIdioma.verIdioma("Ingles"), GestorDeLugares.verLugar("Lugar 1"),GestorDePalabrasClaves.buscarPalabrasClaves("redes"), "Enlace 1", "Resumen 1"));
        
//        
//        System.out.println();
//        
//        System.out.println(GestorDeTipos.borrarTipo(GestorDeTipos.verTipo("Tipo 5")));   
//        System.out.println("Lista Tipos de publicacion (despues de eliminar Tipo 5): ");
//        GestorDeTipos.mostrar(new OrdAlfabNombre());
//        
//        System.out.println();
//
//        System.out.println(GestorDeGrupos.nuevoGrupo("Grupo 1", "Descripcion 1"));
//        System.out.println(GestorDeGrupos.nuevoGrupo("Grupo 2", "Descripcion 2"));
//        System.out.println(GestorDeGrupos.nuevoGrupo("Grupo 3", "Descripcion 3"));
//        System.out.println(GestorDeGrupos.nuevoGrupo("Grupo 4", "Descripcion 4"));
//        System.out.println(GestorDeGrupos.nuevoGrupo("Grupo 5", "Descripcion 5"));
//         
//        
//        System.out.println(GestorDeAutores.nuevoAutor(10, "Apellido10", "Nombre10", Cargo.TITULAR, "Clave10", "Clave10"));
//        System.out.println(GestorDeAutores.nuevoAutor(10, "Apellido999", "Nombre999", Cargo.JTP, "Clave99", "Clave99"));
//        System.out.println(GestorDeAutores.nuevoAutor(20, "Apellido20", "Nombre20", Cargo.ADG, "Clave20", "Clave20"));
//        System.out.println(GestorDeAutores.nuevoAutor(1, "Apellido1", "Nombre1", "1", "Clave1","Clave1"));
//        System.out.println(GestorDeAutores.nuevoAutor(1, "Apellido99", "Nombre99","99", "Clave00","Clave00"));
//        System.out.println(GestorDeAutores.nuevoAutor(2, "Apellido2", "Nombre2","2", "Clave2","Clave2"));
//     
//        System.out.println(GestorDeAutores.modificarAutor(GestorDeAutores.verAutor(10), "Apellido11", "Nombre11", Cargo.JTP, "Clave11", "Clave11"));
//
//        System.out.println(GestorDeAutores.modificarAutor(GestorDeAutores.verAutor(1),"Apellido0", "Nombre0", "9", "Clave0","Clave0"));
//
//       
//        
//        
//        MiembroEnGrupo miembro1 = new MiembroEnGrupo(GestorDeAutores.verAutor(10), GestorDeGrupos.verGrupo("Grupo 1"), Rol.COLABORADOR);
//        MiembroEnGrupo miembro2 = new MiembroEnGrupo(GestorDeAutores.verAutor(10), GestorDeGrupos.verGrupo("Grupo 1"), Rol.COLABORADOR);
//        MiembroEnGrupo miembro3 = new MiembroEnGrupo(GestorDeAutores.verAutor(1), GestorDeGrupos.verGrupo("Grupo 2"), Rol.COLABORADOR);
//        ArrayList<MiembroEnGrupo> listaMiembroEnGrupos1 = new ArrayList<>();
//        ArrayList<MiembroEnGrupo> listaMiembroEnGrupos2 = new ArrayList<>();
//        listaMiembroEnGrupos1.add(miembro1);
//        listaMiembroEnGrupos2.add(miembro2);
//        listaMiembroEnGrupos2.add(miembro3);
//        
//        System.out.println(GestorDeGrupos.agregarMiembros(GestorDeGrupos.verGrupo("Grupo 1"), listaMiembroEnGrupos1));
//        System.out.println(GestorDeGrupos.agregarMiembros(GestorDeGrupos.verGrupo("Grupo 1"), listaMiembroEnGrupos2));
//        System.out.println(GestorDeGrupos.agregarMiembros(GestorDeGrupos.verGrupo("Grupo 2"), listaMiembroEnGrupos1));
//        
//        System.out.println(GestorDeAutores.agregarGrupos(GestorDeAutores.verAutor(10), listaMiembroEnGrupos1));
//        System.out.println(GestorDeAutores.agregarGrupos(GestorDeAutores.verAutor(1), listaMiembroEnGrupos2));
//        
//
//        GestorDeAutores.mostrarAlumnos(new OrdAlumnoDni());
//        
////        System.out.println(GestorDeAutores.quitarGrupos(GestorDeAutores.verAutor(1), listaMiembroEnGrupos1));
//        
//        GestorDeAutores.mostrarAlumnos(new OrdAlumnoDni());
//        
//        System.out.println(GestorDeAutores.borrarAutor(GestorDeAutores.verAutor(10)));
//        
////        System.out.println(GestorDeGrupos.quitarMiembros(GestorDeGrupos.verGrupo("Grupo 1"), listaMiembroEnGrupos1));
////        System.out.println(GestorDeGrupos.quitarMiembros(GestorDeGrupos.verGrupo("Grupo 1"), listaMiembroEnGrupos2));
////        System.out.println(GestorDeGrupos.quitarMiembros(GestorDeGrupos.verGrupo("Grupo 2"), listaMiembroEnGrupos2));
//        
//
//        // CREO UNA PUBLICACION PARA PROBAR LA PERSISTENCIA ANDE BIEN
//        
//        System.out.println(GestorDePalabrasClaves.nuevaPalabraClave("redes 1"));
//        System.out.println(GestorDeLugares.nuevoLugar("Lugar 1"));
//        System.out.println(GestorDeIdioma.nuevoIdioma("Ingles"));
//        System.out.println(GestorDeTipos.nuevoTipo("Tipo 1"));
//        
//        System.out.println(GestorDePublicaciones.nuevaPublicacion("Titulo 1" ,listaMiembroEnGrupos1.get(0),LocalDate.of(2021, 8, 24), GestorDeTipos.verTipo("Tipo 1"), GestorDeIdioma.verIdioma("Ingles"), GestorDeLugares.verLugar("Lugar 1"),GestorDePalabrasClaves.buscarPalabrasClaves("redes 1"), "Enlace 1", "Resumen 1"));
//        
//       

//        GestorDeAutores.mostrar(new OrdAutorAlfabApellidoInv());
//        GestorDeGrupos.mostrar(new OrdAlfabNombre());


        IControladorPrincipal ventana= ControladorVentanaPrincipal.crear(); 
               
        
    }
}
