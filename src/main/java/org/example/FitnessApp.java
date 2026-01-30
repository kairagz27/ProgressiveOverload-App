package org.example;

import java.util.*;

// Класс для записи рекордов (оставляем внутри или выносим)
class SetRecord {
    private int weight, reps;

    public SetRecord(int weight, int reps) {
        this.weight = weight;
        this.reps = reps;
    }

    public String getProgression() {
        if (weight < 100) {
            return weight + "кг x " + (reps + 2);
        } else {
            return (weight + 2) + "кг x 3";
        }
    }

    @Override
    public String toString() {
        return weight + "кг x " + reps;
    }
}

// Наследник (использует базовый класс Exercise из отдельного файла)
class StrengthExercise extends Exercise {
    public StrengthExercise(String name, MuscleGroup group) {
        // Вызываем конструктор базового класса Exercise
        this.name = name;
        this.group = group;
    }

    @Override
    public String getDetails() {
        return "Силовое упражнение: " + name;
    }
}

// Менеджер для работы со списками (логика Milestone 1)
class WorkoutManager {
    private List<Exercise> exercises = new ArrayList<>();

    public void add(Exercise ex) {
        exercises.add(ex);
        System.out.println("✅ Добавлено в локальный список!");
    }

    public void showAll() {
        if (exercises.isEmpty()) {
            System.out.println("Локальный список пуст.");
            return;
        }
        Collections.sort(exercises);
        System.out.println("\n=== ЛОКАЛЬНЫЙ СПИСОК ===");
        for (Exercise ex : exercises) {
            System.out.println(ex);
        }
    }
}

// ГЛАВНЫЙ КЛАСС ПРИЛОЖЕНИЯ
public class FitnessApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DatabaseManager db = new DatabaseManager();

        while (true) {
            try {
                System.out.println("\n=== PERSONAL FITNESS TRACKER (DB MODE) ===");
                System.out.println("1. Добавить упражнение (Write)");
                System.out.println("2. Удалить упражнение (Delete)");
                System.out.println("3. Показать все (Read)");
                System.out.println("4. Обновить вес и повторы (Update)");
                System.out.println("5. Выход");
                System.out.print("Ваш выбор: ");

                String choice = scanner.nextLine();

                if (choice.equals("1")) {
                    System.out.print("Название: "); String name = scanner.nextLine();
                    System.out.print("Группа (ГРУДЬ/СПИНА/РУКИ): "); String group = scanner.nextLine();
                    System.out.print("Вес: "); int w = Integer.parseInt(scanner.nextLine());
                    System.out.print("Повторы: "); int r = Integer.parseInt(scanner.nextLine());
                    db.addExercise(name, group, w, r);

                } else if (choice.equals("2")) {
                    System.out.print("Имя для удаления: ");
                    db.deleteExercise(scanner.nextLine());

                } else if (choice.equals("3")) {
                    db.printAllExercises();

                } else if (choice.equals("4")) {
                    System.out.print("Имя упражнения: "); String name = scanner.nextLine();
                    System.out.print("Новый вес: "); int weight = Integer.parseInt(scanner.nextLine());
                    System.out.print("Новые повторы: "); int reps = Integer.parseInt(scanner.nextLine());
                    // Вызываем метод, который мы создали для Milestone 2
                    db.updateFullExercise(name, weight, reps);

                } else if (choice.equals("5")) {
                    System.out.println("Завершение работы...");
                    break;
                }
            } catch (Exception e) {
                System.out.println("❌ Ошибка ввода! Попробуйте еще раз.");
            }
        }
    }
}