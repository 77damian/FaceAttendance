package pl.projekt;

import pl.projekt.ui.Camera;

import org.bytedeco.javacpp.Loader;
import org.bytedeco.opencv.opencv_java;

import javafx.application.Application;

public class Main {
    public static void main(String[] args) {

        Loader.load(opencv_java.class);

        System.out.println("Uruchamianie aplikacji FaceAttendance");
  
        Application.launch(Camera.class, args);  
    } 
}
