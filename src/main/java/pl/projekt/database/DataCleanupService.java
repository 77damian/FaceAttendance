package pl.projekt.database;

import java.io.File;

public class DataCleanupService {

    // Stałe ścieżki
    private static final String TRAINING_PATH = "data/training";
    private static final String MODEL_PATH     = "src/main/resources/model.xml";

    // Główna metoda czyszcząca wszystko: DB, zdjęcia i model XML.
    public static void clearAllData() {
        System.out.println("[CLEANUP] Rozpoczynam procedurę pełnego resetu danych...");

        // 1. Czyszczenie Bazy Danych
        clearDatabase();
    
        // 2. Czyszczenie plików treningowych
        clearTrainingDirectory(TRAINING_PATH);

        // 3. Usuwanie modelu
        deleteModelFile();
        System.out.println("[CLEANUP] System został przywrócony do stanu fabrycznego.");
    }

    private static void clearDatabase() {
        File studentsFile = new File("data/students.csv");
        if (studentsFile.exists()) studentsFile.delete();

        File attendanceFile = new File("data/attendance.csv");
        if (attendanceFile.exists()) attendanceFile.delete();
        
        System.out.println("[CSV] Pliki danych CSV usunięte.");
    }

    private static void deleteModelFile() {
        File modelFile = new File(MODEL_PATH);
        if (modelFile.exists()) {
            if (modelFile.delete()) {
                System.out.println("[FILES] Plik modelu został usunięty.");
            } else {
                System.err.println("[FILES] Nie udało się usunąć pliku modelu.");
            }
        }
    }

    private static void clearTrainingDirectory(String path) {
        File trainingDir = new File(path);
        if (!trainingDir.exists()) return;

        File[] folders = trainingDir.listFiles();

        if (folders != null) {
            for (File folder : folders) {
                if (folder.isDirectory()) {    
                    // Usuwamy pliki wewnątrz (zdjęcia)
                    File[] files = folder.listFiles();
                    if (files != null) {
                        for (File f : files) f.delete();
                    }
                    // Usuwamy folder studenta
                    folder.delete();
                }
            }
        }
    }
}
