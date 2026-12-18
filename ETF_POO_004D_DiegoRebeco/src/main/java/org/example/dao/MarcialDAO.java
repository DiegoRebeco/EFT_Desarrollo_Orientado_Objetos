package org.example.dao;

import org.example.model.ClaseMarcial;
import org.example.model.Estudiante;

import java.sql.SQLException;
import java.util.List;

public interface MarcialDAO {

    List<ClaseMarcial> obtenerTodos() throws PersistenciaException, SQLException;

    void insertar(ClaseMarcial clase) throws PersistenciaException, SQLException;

    void actualizar(ClaseMarcial clase) throws PersistenciaException;

    void eliminar(int id) throws PersistenciaException;
}
