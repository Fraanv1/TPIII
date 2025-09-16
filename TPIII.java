/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tpiii;

/**
 *
 * @author Frappo
 */
public class TPIII {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // 1. Estudiante
        Estudiante est = new Estudiante("Pedro", "Tevéz", "Programación II", 7.5);
        est.mostrarInfo();
        est.subirCalificacion(1.5);
        est.bajarCalificacion(0.5);
        est.mostrarInfo();

        System.out.println("-------------------");

        // 2. Mascota
        Mascota mascota = new Mascota("Manchas", "Perro", 3);
        mascota.mostrarInfo();
        mascota.cumplirAnios();
        mascota.mostrarInfo();

        System.out.println("-------------------");

        // 3. Libro
        Libro libro = new Libro("El Quijote", "Cervantes", 1605);
        System.out.println(libro.getTitulo() + " - " + libro.getAutor() + " - " + libro.getAnioPublicacion());
        libro.setAnioPublicacion(3000); // inválido
        libro.setAnioPublicacion(2005); // válido
        System.out.println(libro.getTitulo() + " - " + libro.getAutor() + " - " + libro.getAnioPublicacion());

        System.out.println("-------------------");

        // 4. Gallinas
        Gallina g1 = new Gallina(1, 2);
        Gallina g2 = new Gallina(2, 1);
        g1.ponerHuevo();
        g1.ponerHuevo();
        g2.envejecer();
        g1.mostrarEstado();
        g2.mostrarEstado();

        System.out.println("-------------------");

        // 5. Nave espacial
        NaveEspacial nave = new NaveEspacial("Apollo", 50);
        nave.mostrarEstado();
        nave.avanzar(20); // no alcanza
        nave.recargarCombustible(40);
        nave.despegar();
        nave.avanzar(15);
        nave.mostrarEstado();
    }
    
}
