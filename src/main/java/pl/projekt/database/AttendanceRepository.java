package pl.projekt.database;

import pl.projekt.model.Student;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class AttendanceRepository {
    private static final String CSV_FILE = "data/attendance.csv";
    private StudentRepository studentRepo = new StudentRepository();

    public void initTable() {
        File file = new File(CSV_FILE);
        File parent = file.getParentFile();
        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }
        if (!file.exists()) {
            try {
                file.createNewFile();
                System.out.println("[CSV] Plik attendance.csv jest gotowy.");
            } catch (IOException e) {
                System.err.println("[CSV] Błąd inicjalizacji attendance.csv");
            }
        }
    }

    private String getTodayDate() {
        return new SimpleDateFormat("yyyy-MM-dd").format(new Date());
    }

    public void addAttendance(int studentId) {
        if (getTodaysAttendanceIds().contains(studentId)) {
            return;
        }
        try (PrintWriter pw = new PrintWriter(new FileWriter(CSV_FILE, true))) {
            String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
            pw.println(studentId + "," + timestamp);
            System.out.println("[CSV] Zarejestrowano obecność ID: " + studentId);
        } catch (IOException e) {
            System.err.println("[CSV Error] Błąd zapisu obecności: " + e.getMessage());
        }
    }

    public void clearTodaysAttendance() {
        String today = getTodayDate();
        List<String> toKeep = new ArrayList<>();
        File file = new File(CSV_FILE);
        if(!file.exists()) return;
        
        try (BufferedReader br = new BufferedReader(new FileReader(CSV_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 2) {
                    if (!parts[1].startsWith(today)) {
                        toKeep.add(line);
                    }
                }
            }
        } catch (IOException e) {
            // ignore
        }
        try (PrintWriter pw = new PrintWriter(new FileWriter(CSV_FILE))) {
            for (String line : toKeep) {
                pw.println(line);
            }
        } catch (IOException e) {
            System.err.println("[CSV Error] " + e.getMessage());
        }
    }

    public List<Integer> getTodaysAttendanceIds() {
        List<Integer> ids = new ArrayList<>();
        String today = getTodayDate();
        File file = new File(CSV_FILE);
        if(!file.exists()) return ids;
        
        try (BufferedReader br = new BufferedReader(new FileReader(CSV_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 2 && parts[1].startsWith(today)) {
                    try {
                        ids.add(Integer.parseInt(parts[0]));
                    } catch (NumberFormatException e) {
                        // ignore
                    }
                }
            }
        } catch (IOException e) {
            // ignore
        }
        return ids;
    }

    public List<String> getTodaysAttendanceLog() {
        List<String> log = new ArrayList<>();
        String today = getTodayDate();
        Map<Integer, Student> studentsMap = new HashMap<>();
        for (Student s : studentRepo.findAll()) {
            studentsMap.put(s.getId(), s);
        }

        File file = new File(CSV_FILE);
        if(!file.exists()) return log;

        try (BufferedReader br = new BufferedReader(new FileReader(CSV_FILE))) {
            String line;
            List<String> entries = new ArrayList<>();
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 2 && parts[1].startsWith(today)) {
                    int studentId = Integer.parseInt(parts[0]);
                    Student s = studentsMap.get(studentId);
                    if (s != null) {
                        String time = parts[1].substring(11); // gets HH:mm:ss
                        entries.add("✅ " + s.getName() + " " + s.getSurname() + " (" + time + ")");
                    }
                }
            }
            Collections.reverse(entries);
            log.addAll(entries);
        } catch (IOException | NumberFormatException e) {
            // ignore
        }
        return log;
    }
}
