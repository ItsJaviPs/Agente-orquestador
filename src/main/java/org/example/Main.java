package org.example;

import org.example.models.Alumno;
import org.example.repositories.AlumnoRepository;
import org.example.services.AlumnoService;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        AlumnoService alumnoService = new AlumnoService(new AlumnoRepository());

        try {
            alumnoService.cargarDatosDePrueba();

            System.out.println("===== TODOS LOS ALUMNOS =====");
            for (Alumno alumno : alumnoService.listarTodos()) {
                System.out.println(alumno);
            }

            String nombreBuscado = "Ana";
            System.out.println("\n===== BÚSQUEDA POR NOMBRE: " + nombreBuscado + " =====");
            List<Alumno> encontrados = alumnoService.buscarPorNombre(nombreBuscado);
            if (encontrados.isEmpty()) {
                System.out.println("No se ha encontrado ningún alumno con ese nombre.");
            } else {
                encontrados.forEach(System.out::println);
            }
        } finally {
            SessionFactoryProvider.cerrar();
        }
    }
}
