# RentIt

## Wymagania
- JDK 21 lub nowszy
- Maven
- IntelliJ IDEA

## Budowanie projektu

1. Otwórz projekt RentIt w IntelliJ IDEA.
2. Poczekaj na załadowanie zależności Maven.
3. Otwórz terminal w głównym katalogu projektu.
4. Wykonaj polecenie:

```bash
mvn clean package
```

Polecenie czyści poprzednie pliki wynikowe, kompiluje projekt i uruchamia testy.

## Uruchamianie aplikacji

1. Otwórz plik `src/main/java/pl/rentit/ui/Main.java`.
2. Uruchom metodę `main()` przyciskiem Run.

Aplikacja uruchamia się w konsoli.

## Uruchamianie testów

Aby uruchomić testy jednostkowe, wykonaj w terminalu, w głównym katalogu projektu:

```bash
mvn test
```

Testy można również uruchomić w IntelliJ IDEA:

1. Otwórz panel Maven.
2. Rozwiń sekcję `Lifecycle`.
3. Kliknij dwukrotnie `test`.

Testy jednostkowe projektu wykorzystują JUnit 5.