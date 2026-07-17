package pl.projekt.database;

import pl.projekt.model.Student;

import java.io.*;
import java.util.*;

public class StudentRepository {
    private static final String CSV_FILE = "data/students.csv";

    public void initTable() {
        File file = new File(CSV_FILE);
        File parent = file.getParentFile();
        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }
        if (!file.exists()) {
            try {
                file.createNewFile();
                System.out.println("Plik students.csv jest gotowy.");
            } catch (IOException e) {
                System.out.println("Błąd inicjalizacji pliku students.csv: " + e.getMessage());
            }
        }
    }

    public List<Student> findAll() {
        List<Student> students = new ArrayList<>();
        File file = new File(CSV_FILE);
        if (!file.exists()) return students;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 4) {
                    students.add(new Student(
                        Integer.parseInt(parts[0]), parts[1], parts[2], parts[3]
                    ));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Błąd odczytu CSV: " + e.getMessage());
        }
        return students;
    }

    private void saveAll(List<Student> students) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(CSV_FILE))) {
            for (Student s : students) {
                pw.println(s.getId() + "," + s.getStudentIndex() + "," + s.getName() + "," + s.getSurname());
            }
        } catch (IOException e) {
            System.out.println("Błąd zapisu CSV: " + e.getMessage());
        }
    }

    public void add(Student student) {
        if (existsByIndex(student.getStudentIndex())) {
            System.err.println("[BŁĄD] Student z indeksem " + student.getStudentIndex() + " już istnieje!");
            return;
        }
        List<Student> students = findAll();
        int maxId = 0;
        for (Student s : students) {
            if (s.getId() > maxId) maxId = s.getId();
        }
        student.setId(maxId + 1);
        students.add(student);
        saveAll(students);
        System.out.println("[CSV] Zarejestrowano: " + student.getName() + " (Indeks: " + student.getStudentIndex() + ")");
    }

    public boolean existsByIndex(String index) {
        for (Student s : findAll()) {
            if (s.getStudentIndex().equals(index)) return true;
        }
        return false;
    }

    public Map<Integer, Student> findAllAsMap() {
        Map<Integer, Student> map = new HashMap<>();
        for (Student s : findAll()) {
            try {
                map.put(Integer.parseInt(s.getStudentIndex()), s);
            } catch (NumberFormatException e) {
                // ignore
            }
        }
        return map;
    }

    public void deleteStudent(int id, String studentIndex) {
        List<Student> students = findAll();
        students.removeIf(s -> s.getId() == id);
        saveAll(students);
        System.out.println("[CSV] Uczeń o ID " + id + " został usunięty.");

        File studentDir = new File("data/training/" + studentIndex);
        if (studentDir.exists()) {
            File[] files = studentDir.listFiles();
            if (files != null) {
                for (File f : files) f.delete();
            }
            studentDir.delete();
            System.out.println("[FILES] Folder twarzy usunięty.");
        }
    }

    public void updateStudent(Student student) {
        List<Student> students = findAll();
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == student.getId()) {
                students.set(i, student);
                break;
            }
        }
        saveAll(students);
        System.out.println("[CSV] Zaktualizowano dane: " + student.getName() + " " + student.getSurname());
    }
}
