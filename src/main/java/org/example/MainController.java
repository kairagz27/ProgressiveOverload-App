package org.example;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class MainController {
    // ТАБЛИЦА 1: ТЕКУЩИЕ РЕЗУЛЬТАТЫ
    @FXML private TableView<ExerciseRow> exerciseTable;
    @FXML private TableColumn<ExerciseRow, String> nameCol;
    @FXML private TableColumn<ExerciseRow, String> groupCol;
    @FXML private TableColumn<ExerciseRow, Integer> weightCol;
    @FXML private TableColumn<ExerciseRow, Integer> repsCol;

    // ТАБЛИЦА 2: СЛЕДУЮЩАЯ ТРЕНИРОВКА (ПРОГРЕССИЯ)
    @FXML private TableView<ExerciseRow> nextWorkoutTable;
    @FXML private TableColumn<ExerciseRow, String> nextNameCol;
    @FXML private TableColumn<ExerciseRow, String> nextGroupCol;
    @FXML private TableColumn<ExerciseRow, String> nextWeightCol; // Расчетный вес
    @FXML private TableColumn<ExerciseRow, String> nextRepsCol;   // Расчетные повторы

    // ПОЛЯ ВВОДА
    @FXML private TextField nameField;
    @FXML private TextField weightField;
    @FXML private TextField repsField;
    @FXML private TextField groupField;

    private DatabaseManager db = new DatabaseManager();

    @FXML
    public void initialize() {
        // Настройка первой таблицы
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        groupCol.setCellValueFactory(new PropertyValueFactory<>("group"));
        weightCol.setCellValueFactory(new PropertyValueFactory<>("weight"));
        repsCol.setCellValueFactory(new PropertyValueFactory<>("reps"));

        // Настройка второй таблицы (Next Workout)
        // Она берет те же данные, но использует методы-калькуляторы из ExerciseRow
        nextNameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        nextGroupCol.setCellValueFactory(new PropertyValueFactory<>("group"));

        // ВАЖНО: Эти имена должны совпадать с getCalculatedNextWeight и getCalculatedNextReps в ExerciseRow
        nextWeightCol.setCellValueFactory(new PropertyValueFactory<>("calculatedNextWeight"));
        nextRepsCol.setCellValueFactory(new PropertyValueFactory<>("calculatedNextReps"));

        refreshTable();
    }

    private void refreshTable() {
        ObservableList<ExerciseRow> data = db.getAllForTable();
        exerciseTable.setItems(data);
        nextWorkoutTable.setItems(data); // Загружаем одни и те же данные в обе таблицы
    }

    @FXML
    private void handleAddExercise() {
        try {
            String name = nameField.getText();
            String group = (groupField != null && !groupField.getText().isEmpty()) ? groupField.getText() : "ГРУДЬ";
            int weight = Integer.parseInt(weightField.getText());
            int reps = Integer.parseInt(repsField.getText());

            db.addExercise(name, group, weight, reps);

            refreshTable();
            clearFields();
        } catch (Exception e) {
            System.out.println("Ошибка ввода данных: " + e.getMessage());
        }
    }

    private void clearFields() {
        nameField.clear();
        weightField.clear();
        repsField.clear();
        if(groupField != null) groupField.clear();
    }

    @FXML
    private void handleDeleteExercise() {
        ExerciseRow selected = exerciseTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            db.deleteExercise(selected.getName());
            refreshTable();
        }
    }

    @FXML
    private void handleUpdateWeight() {
        try {
            String name = nameField.getText();
            int weight = Integer.parseInt(weightField.getText());
            int reps = Integer.parseInt(repsField.getText());

            if (!name.isEmpty()) {
                db.updateFullExercise(name, weight, reps);
                refreshTable();
                System.out.println("✅ Данные для " + name + " обновлены!");
            }
        } catch (NumberFormatException e) {
            System.out.println("❌ Ошибка: Введите корректные числа.");
        }
    }

    @FXML
    private void handleApplyProgression() {
        ExerciseRow selected = exerciseTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            selected = nextWorkoutTable.getSelectionModel().getSelectedItem();
        }

        if (selected != null) {
            if (selected.getReps() >= 12) {
                int newWeight = selected.getWeight() + 2;
                int newReps = 10;

                db.updateFullExercise(selected.getName(), newWeight, newReps);
                refreshTable();
                System.out.println("💪 Прогрессия применена!");
            } else {
                System.out.println("⚠ Рано! Сначала добей 12 повторов.");
            }
        }
    }
}