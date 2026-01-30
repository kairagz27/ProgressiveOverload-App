package org.example;

public class ExerciseRow {
    private String name;
    private String group;
    private int weight;
    private int reps;

    public ExerciseRow(String name, String group, int weight, int reps) {
        this.name = name;
        this.group = group;
        this.weight = weight;
        this.reps = reps;
    }

    // Расчет веса для нижней таблицы
    public String getCalculatedNextWeight() {
        if (this.reps >= 12) {
            // Если сделал 12 или больше, на следующей тренировке +2 кг
            return (this.weight + 2) + " кг";
        }
        // Если меньше 12, вес не меняем
        return this.weight + " кг";
    }

    // Расчет повторов для нижней таблицы
    public String getCalculatedNextReps() {
        if (this.reps >= 12) {
            // Если цель достигнута, откатываемся на 10 повторов, но с новым весом
            return "10 (Start)";
        } else if (this.reps == 11) {
            // Если сделал 11, план на завтра — 12
            return "12 (Target) 🔥";
        } else {
            // Во всех остальных случаях (например, сделал 8, 9 или 10) — просто +2 повтора
            return (this.reps + 2) + " (Plan)";
        }
    }

    // Геттеры обязательны для работы таблицы в JavaFX!
    public String getName() { return name; }
    public String getGroup() { return group; }
    public int getWeight() { return weight; }
    public int getReps() { return reps; }
}