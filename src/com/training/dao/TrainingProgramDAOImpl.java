package com.training.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.training.dbconnection.DBConnectionPool;

public class TrainingProgramDAOImpl implements TrainingProgramDAO {

    @Override
    public ResultSet fetchProgramsAndSessions() throws SQLException {
        String sql =
            "SELECT tp.id AS program_id, tp.title AS program_title, tp.description, tp.program_rating, " +
            "       s.id AS session_id, s.title AS session_title, s.session_date, s.duration, s.rating AS session_rating, " +
            "       t.id, t.name AS trainer_name, t.trainer_rating " +
            "FROM training_program tp " +
            "LEFT JOIN session s ON tp.id = s.program_id " +
            "LEFT JOIN trainer t ON s.trainer_id = t.id " +
            "ORDER BY tp.id, s.id";

        Connection conn = DBConnectionPool.getDataSource().getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        return stmt.executeQuery();
    }
}
