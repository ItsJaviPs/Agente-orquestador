package org.example.services;

import org.example.models.Alumno;
import org.example.models.Nota;
import org.example.repositories.AlumnoRepository;

import java.util.List;

public class AlumnoService {

    private final AlumnoRepository alumnoRepository;

    public AlumnoService(AlumnoRepository alumnoRepository) {
        this.alumnoRepository = alumnoRepository;
    }

    public void guardar(Alumno alumno) {
        alumnoRepository.guardar(alumno);
    }

    public List<Alumno> listarTodos() {
        return alumnoRepository.listarTodos();
    }

    public List<Alumno> buscarPorNombre(String nombre) {
        return alumnoRepository.buscarPorNombre(nombre);
    }

    public void cargarDatosDePrueba() {
        if (!alumnoRepository.listarTodos().isEmpty()) {
            return;
        }

        Alumno ana = new Alumno("Ana", "García López", "ana.garcia@cesur.es");
        ana.agregarNota(new Nota("Acceso a Datos", 8.5));
        ana.agregarNota(new Nota("Desarrollo de Interfaces", 9.0));
        ana.agregarNota(new Nota("Programación de Servicios y Procesos", 7.25));

        Alumno luis = new Alumno("Luis", "Martín Ruiz", "luis.martin@cesur.es");
        luis.agregarNota(new Nota("Acceso a Datos", 5.0));
        luis.agregarNota(new Nota("Desarrollo de Interfaces", 6.5));
        luis.agregarNota(new Nota("Sistemas de Gestión Empresarial", 4.75));

        Alumno marta = new Alumno("Marta", "Sánchez Gil", "marta.sanchez@cesur.es");
        marta.agregarNota(new Nota("Acceso a Datos", 9.5));
        marta.agregarNota(new Nota("Programación Multimedia y Dispositivos Móviles", 8.0));

        Alumno pablo = new Alumno("Pablo", "Romero Díaz", "pablo.romero@cesur.es");
        pablo.agregarNota(new Nota("Desarrollo de Interfaces", 6.0));
        pablo.agregarNota(new Nota("Programación de Servicios y Procesos", 7.0));
        pablo.agregarNota(new Nota("Sistemas de Gestión Empresarial", 8.25));
        pablo.agregarNota(new Nota("Inglés", 5.5));

        guardar(ana);
        guardar(luis);
        guardar(marta);
        guardar(pablo);
    }
}
