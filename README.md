# FaceAttend – System Rejestracji Obecności

Projekt „FaceAttend” to aplikacja, której celem jest automatyczne rozpoznawanie twarzy studentów i rejestrowanie ich obecności na zajęciach z wykorzystaniem kamery. System przechwytuje obraz w czasie rzeczywistym, wykrywa twarze, a następnie porównuje je z wcześniej zapisanymi danymi biometrycznymi w bazie, aby zidentyfikować konkretne osoby. Po osiągnięciu odpowiedniego poziomu pewności rozpoznania automatycznie zapisuje obecność wraz z datą i godziną. Aplikacja umożliwia również dodawanie nowych studentów poprzez rejestrację ich twarzy, przechowywanie danych w lokalnych plikach CSV oraz generowanie statystyk frekwencji, takich jak procent obecności czy liczba nieobecności. Dodatkowo system przewiduje możliwość ręcznej korekty danych przez prowadzącego. Całość została zaprojektowana z myślą o wydajnym działaniu w czasie rzeczywistym oraz wysokiej skuteczności rozpoznawania.


======================================================================
     INSTRUKCJA URUCHOMIENIA PROJEKTU FACEATTEND 
======================================================================

Aplikacja do poprawnego działania wymaga dostępu do fizycznej kamery 
podłączonej do komputera. 


1. WYMAGANIA WSTĘPNE (DLA WSZYSTKICH SYSTEMÓW)
----------------------------------------------------------------------
Upewnij się, że na Twoim systemie operacyjnym zainstalowane są:
  * Java (JDK) w wersji 21
  * Apache Maven (skonfigurowany w zmiennych środowiskowych PATH)


2. SPOSÓB URUCHOMIENIA
----------------------------------------------------------------------

  Krok 1: Otwórz Wiersz polecenia (cmd), terminal Linux lub konsolę w IDE.
  Krok 2: Używając polecenia 'cd', przejdź bezpośrednio do folderu projektu.
          (Przykład: Jeśli projekt leży w Pulpit\FaceAttendance, 
          musisz znajdować się dokładnie w folderze FaceAttendance).
          
  Krok 3: Uruchom aplikację za pomocą gotowej komendy Mavena:    
          Komenda:
          mvn clean compile exec:java -Dexec.mainClass="pl.projekt.Main"


3. ROZWIĄZYWANIE NAJCZĘSTSZYCH PROBLEMÓW
----------------------------------------------------------------------
  * Błąd: "The term 'mvn' is not recognized" / "mvn: command not found"
    Oznacza, że system operacyjny nie widzi zainstalowanego Mavena. Upewnij się, 
    że Maven jest zainstalowany i dodany do zmiennych PATH. Alternatywą jest 
    uruchomienie projektu w środowisku IDE (np. IntelliJ IDEA), które posiada 
    wbudowanego Mavena.

  * Błąd: "Nie można wczytać modelu z: (...)"
    Aplikacja szuka modelu w złym miejscu. Najprawdopodobniej uruchomiłeś komendę 
    Mavena będąc w złym folderze (np. jesteś wyżej na Pulpicie zamiast w samym 
    katalogu FaceAttendance). Użyj komendy 'cd', aby wejść do prawidłowego katalogu.

  * Błąd: "can't open camera by index" (wraz z zamknięciem aplikacji)
    Twój system fizycznie nie widzi kamery. Upewnij się, że kamera nie jest zablokowana fizycznym suwakiem lub przyciskiem na klawiaturze.
    
======================================================================
