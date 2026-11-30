package org.example;

import java.util.ArrayList;

public class EstudianteControlador {
    // Aquí se guardan los datos en memoria
    private ArrayList<Estudiante> estudiantes;

    public EstudianteControlador() {
        estudiantes = new ArrayList<>();
    }

    public void agregarEstudiante(Estudiante estudiante) {
        estudiantes.add(estudiante);
    }

    public ArrayList<Estudiante> listarEstudiante() {
        return estudiantes;
    }

    public Estudiante buscarEstudiante(int codigo) {
        for (Estudiante est : estudiantes) {
            if (est.getCodigo() == codigo) {
                return est;
            }
        }
        return null; // Si no lo encuentra
    }

    public void editarEstudiante(int codigo, Estudiante nuevoEstudiante) {
        Estudiante est = buscarEstudiante(codigo);
        if (est != null) {
            est.setNombres(nuevoEstudiante.getNombres());
            est.setApellidos(nuevoEstudiante.getApellidos());
            // Por lo general el código no se edita, pero si quieres hacerlo:
            // est.setCodigo(nuevoEstudiante.getCodigo());
        }
    }

    public void eliminarEstudiante(int codigo) {
        Estudiante est = buscarEstudiante(codigo);
        if (est != null) {
            estudiantes.remove(est);
        }
    }
}
