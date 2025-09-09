package com.training.dao;

import java.sql.ResultSet;
import java.sql.SQLException;

public interface TrainingProgramDAO {
    ResultSet fetchProgramsAndSessions() throws SQLException;
}
