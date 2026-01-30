package org.example; // Проверь, что пакет совпадает с твоей структурой

import java.sql.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class DatabaseManager {
    private static final String URL = "jdbc:postgresql://localhost:5439/FitnessAppDB";
    private static final String USER = "postgres";
    private static final String PASS = "061035Agzam";

    public Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public void addExercise(String name, String group, int weight, int reps) {
        String sql = "INSERT INTO exercises(name, muscle_group, weight, reps) VALUES(?, ?, ?, ?)";
        try (Connection conn = connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setString(2, group);
            pstmt.setInt(3, weight);
            pstmt.setInt(4, reps);
            pstmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    // МЕТОД ДЛЯ ТАБЛИЦЫ (Его ждет MainController в строке 32)
    public ObservableList<ExerciseRow> getAllForTable() {
        ObservableList<ExerciseRow> list = FXCollections.observableArrayList();
        String sql = "SELECT * FROM exercises";
        try (Connection conn = connect(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new ExerciseRow(
                        rs.getString("name"),
                        rs.getString("muscle_group"),
                        rs.getInt("weight"),
                        rs.getInt("reps")
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public void deleteExercise(String name) {
        String sql = "DELETE FROM exercises WHERE name = ?";
        try (Connection conn = connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    // МЕТОД ОБНОВЛЕНИЯ (Его ждет FitnessApp и кнопка Update)
    public void updateFullExercise(String name, int weight, int reps) {
        String sql = "UPDATE exercises SET weight = ?, reps = ? WHERE name = ?";
        try (Connection conn = connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, weight);
            pstmt.setInt(2, reps);
            pstmt.setString(3, name);
            pstmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void printAllExercises() {
        String sql = "SELECT * FROM exercises";
        try (Connection conn = connect(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                System.out.printf("%-15s | %dкг x %d\n", rs.getString("name"), rs.getInt("weight"), rs.getInt("reps"));
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }
}