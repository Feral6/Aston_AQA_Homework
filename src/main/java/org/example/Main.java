package org.example;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set<Student> students = new HashSet<>();
        students.add(new Student("Иван", "Г-1", 1, List.of(5, 4, 5)));
        students.add(new Student("Мария", "Г-1", 1, List.of(2, 3, 2)));
        students.add(new Student("Олег", "Г-1", 1, List.of(3, 3, 3)));
        students.add(new Student("Пётр", "Г-2", 2, List.of(3, 3, 4)));
        students.add(new Student("Анна", "Г-2", 2, List.of(2, 2, 3)));

        System.out.println("=== До ===");
        printStudents(students, 1);
        printStudents(students, 2);

        removeBadStudents(students);
        promoteStudents(students);

        System.out.println("=== После ===");
        printStudents(students, 1);
        printStudents(students, 2);
        printStudents(students, 3);

        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Иванов", "+375291111111");
        phoneBook.add("Иванов", "+375292222222");
        phoneBook.add("Петров", "+375293333333");

        System.out.println("=== Справочник ===");
        System.out.println("Иванов: " + phoneBook.get("Иванов"));
        System.out.println("Петров: " + phoneBook.get("Петров"));
        System.out.println("Сидоров: " + phoneBook.get("Сидоров"));
    }

    public static void removeBadStudents(Set<Student> students) {
        Iterator<Student> iterator = students.iterator();
        while (iterator.hasNext()) {
            Student student = iterator.next();
            if (student.getAverage() < 3) {
                iterator.remove();
            }
        }
    }

    public static void promoteStudents(Set<Student> students) {
        for (Student student : students) {
            if (student.getAverage() >= 3) {
                student.setCourse(student.getCourse() + 1);
            }
        }
    }

    public static void printStudents(Set<Student> students, int course) {
        System.out.println("Курс " + course + ":");
        for (Student student : students) {
            if (student.getCourse() == course) {
                System.out.println(student.getName());
            }
        }
    }
}