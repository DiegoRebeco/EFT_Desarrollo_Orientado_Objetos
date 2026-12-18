package org.example.dao;

import org.example.conexion.ConexionDB;
import org.example.model.ClaseGrupal;
import org.example.model.ClaseIndividual;
import org.example.model.ClaseMarcial;
import org.example.model.Estudiante;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MarcialSQLDAO implements MarcialDAO {

    private static final int INDIVIDUAL = 1;
    private static final int GRUPAL = 2;

    @Override
    public List<ClaseMarcial> obtenerTodos() throws PersistenciaException, SQLException {
        List<ClaseMarcial> lista = new ArrayList<>();

        String sql = "SELECT id_clase, id_tipo, codigo, duracion_meses, meses_cursados, "
                + "arte_marcial, estado, prueba_ingreso, sala_privada, duracion_sparring, numero_integrantes "
                + "FROM clase ORDER BY id_clase";

        try(Connection con = ConexionDB.getConnection();
            PreparedStatement st = con.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
        ) {
            while(rs.next()){
                lista.add(mapear(rs));
            }

        } catch (SQLException e){
            throw new RuntimeException(e);
        } return lista;
    }

    @Override
    public void insertar(ClaseMarcial claseMarcial) throws PersistenciaException, SQLException {
        String SQL_INSERTAR = "INSERT INTO clase (id_tipo, codigo, duracion_meses, meses_cursados, "
                + "arte_marcial, estado = ?, prueba_ingreso, sala_privada, duracion_sparring, numero_integrantes) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try(Connection con = ConexionDB.getConnection();
            PreparedStatement ps = con.prepareStatement(SQL_INSERTAR)
        ) {
            ps.setString(2, claseMarcial.getCodigo());
            ps.setInt(3, claseMarcial.getDuracionMeses());
            ps.setInt(4, claseMarcial.getMesesCursados());
            ps.setString(5,claseMarcial.getArteMarcial());
            ps.setString(6,claseMarcial.getEstado());

            if(claseMarcial instanceof  ClaseIndividual individual){
                ps.setInt(1, INDIVIDUAL);
                ps.setBoolean(7, individual.isPrueba_ingreso());
                ps.setBoolean(8, individual.SalaPrivada());
                ps.setNull(9, Types.INTEGER);
                ps.setNull(10, Types.INTEGER);
            }
            if (claseMarcial instanceof ClaseGrupal grupal){
                ps.setInt(1, GRUPAL);
                ps.setNull(7, Types.BOOLEAN);
                ps.setNull(8, Types.BOOLEAN);
                ps.setInt(9,grupal.getDuracion_sparring());
                ps.setInt(10, grupal.getIntegrantes());
            }

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("No fue posible registrar la clase " + claseMarcial.getCodigo() + ".", e);
        }
    }

    @Override
    public void actualizar(ClaseMarcial claseMarcial) throws PersistenciaException {
        String SQL_ACTUALIZAR = "UPDATE clase SET id_tipo = ?, codigo = ?, duracion_meses = ?, "
                + "meses_cursados = ?, arte_marcial = ?, estado = ?, prueba_ingreso = ?, sala_privada = ?, "
                + "duracion_sparring = ?, numero_integrantes = ? WHERE id_clase = ?";

        try (Connection con = ConexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(SQL_ACTUALIZAR)
        ) {
            ps.setString(2, claseMarcial.getCodigo());
            ps.setInt(3, claseMarcial.getDuracionMeses());
            ps.setInt(4, claseMarcial.getMesesCursados());
            ps.setString(5,claseMarcial.getArteMarcial());
            ps.setString(6,claseMarcial.getEstado());

            if(claseMarcial instanceof  ClaseIndividual individual){
                ps.setInt(1, INDIVIDUAL);
                ps.setBoolean(7, individual.isPrueba_ingreso());
                ps.setBoolean(8, individual.SalaPrivada());
                ps.setNull(9, Types.INTEGER);
                ps.setNull(10, Types.INTEGER);
            }
            if (claseMarcial instanceof ClaseGrupal grupal){
                ps.setInt(1, GRUPAL);
                ps.setNull(7, Types.BOOLEAN);
                ps.setNull(8, Types.BOOLEAN);
                ps.setInt(9,grupal.getDuracion_sparring());
                ps.setInt(10, grupal.getIntegrantes());
            }
            ps.setInt(9, claseMarcial.getId());


            ps.executeUpdate();
            if (ps.executeUpdate() == 0) {
                String error = "No se pudo actualizar";
                throw new PersistenciaException(error);
            }


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void eliminar(int id) throws PersistenciaException {
        String SQL_DELETE = "DELETE FROM clase WHERE id_clase = ?";

        String error = "No fue posible eliminar la clase.";
        try (Connection con = ConexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(SQL_DELETE)) {
            ps.setInt(1, id);
            if (ps.executeUpdate() == 0) {
                throw new PersistenciaException(error);
            }
        } catch (SQLException e) {
            throw new PersistenciaException(error, e);
        }
    }

    private ClaseMarcial mapear(ResultSet rs) throws SQLException {
        String codigo = rs.getString("codigo");
        int duracion = rs.getInt("duracion_meses");
        int cursado = rs.getInt("meses_cursados");
        String arte = rs.getString("arte_marcial");
        int integrantes = rs.getInt("integrantes");
        int sparring = rs.getInt("duracion_sparring");

        ClaseMarcial claseMarcial;
        if (rs.getInt("id_tipo") == INDIVIDUAL) {

            ClaseIndividual solo = new ClaseIndividual(codigo, duracion, cursado, arte);
            if (rs.getBoolean("tieneSalaPrivada")) {
                solo.asignarSala();
            }
            if (rs.getBoolean("prueba_ingreso")) {
                solo.esValida();
            }
            claseMarcial = solo;
        } else {
            claseMarcial = new ClaseGrupal(codigo, duracion, cursado, arte, integrantes, sparring);
        }
        claseMarcial.setId(rs.getInt("id"));
        return claseMarcial;
    }
}
