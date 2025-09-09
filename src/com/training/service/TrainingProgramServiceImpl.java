package com.training.service;

import com.training.dao.TrainingProgramDAO;
import com.training.dao.TrainingProgramDAOImpl;
import java.sql.*;

public class TrainingProgramServiceImpl implements TrainingProgramService {

    private TrainingProgramDAO dao = new TrainingProgramDAOImpl();

    @Override
    public void showAll() {
        try (ResultSet rs = dao.fetchProgramsAndSessions()) {
            int currentProgram = -1;

            while (rs.next()) {
                int programId = rs.getInt("program_id");

                // Print program only once
                if (programId != currentProgram) {
                    System.out.println("\n============================================================================");
                    System.out.println("Program        : " + rs.getString("program_title"));
                    System.out.println("Description    : " + rs.getString("description"));
                    System.out.println("Overall Rating : " + rs.getDouble("program_rating"));
                    System.out.println("----------------------------------------------------------------------------");
                    System.out.println("📅 Sessions:\n");
                    currentProgram = programId;
                }

                int sessionId = rs.getInt("session_id");
                if (sessionId != 0) {
                    System.out.println("   • " + rs.getString("session_title"));
                    System.out.println("     Date     : " + rs.getDate("session_date"));
                    System.out.println("     Duration : " + rs.getInt("duration") + " hrs");
                    System.out.println("     Rating   : " + rs.getDouble("session_rating"));
                    System.out.println("     Trainer  : " + rs.getString("trainer_name")
                            + " (Rating: " + rs.getDouble("trainer_rating") + ")");
                    System.out.println();
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

