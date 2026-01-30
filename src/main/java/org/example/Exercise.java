package org.example;

import jakarta.persistence.*;

@Entity
@Table(name = "exercises")
// Убираем abstract!
public class Exercise implements Comparable<Exercise> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    protected String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "muscle_group")
    protected MuscleGroup group;

    protected int weight;
    protected int reps;

    public Exercise() {} // Пустой конструктор (очень важен!)

    // Теперь это обычный метод, а не абстрактный
    public String getDetails() {
        return "Упражнение: " + name;
    }

    public String getNextWorkout() {
        // Твоя логика: если reps >= 12, то вес +2кг, повторы -2
        if (this.reps >= 12) {
            int nextWeight = this.weight + 2;
            int nextReps = 10; // Сбрасываем до 10 для нового цикла
            return nextWeight + " кг x " + nextReps;
        }
        // Если еще не дотянул до 12, цель — добить до 12 с тем же весом
        return this.weight + " кг x 12 (Цель)";
    }

    @Override
    public int compareTo(Exercise o) {
        return this.name.compareToIgnoreCase(o.name);
    }

    // Геттеры и сеттеры (оставь те, что мы писали в прошлый раз)
    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public MuscleGroup getGroup() { return group; }
    public void setGroup(MuscleGroup group) { this.group = group; }
    public int getWeight() { return weight; }
    public void setWeight(int weight) { this.weight = weight; }
    public int getReps() { return reps; }
    public void setReps(int reps) { this.reps = reps; }
}