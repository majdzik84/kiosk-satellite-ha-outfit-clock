# 1.9.0 — konfiguracja bez generatora

Wymaga **KioskSatellite 2026.12.19 lub nowszego**, Android API 24+.

## Aktualizacja

Zaktualizuj wtyczkę z tego samego repozytorium bez odinstalowywania. Przy pierwszym włączeniu opcja „Automatyczne przeniesienie” kopiuje dotychczasowe encje, nazwy, rozmiary, ikony, kolory, położenie i widoczność paska oraz motyw do formularzy, po czym zapisuje tryb „Formularze”. Pozostałe ustawienia zegara i pogody pozostają zapisane. Nie ma potrzeby używania konfiguratora HTML.

## Ustawienia na tablecie i w Remote Admin

- **Ikony informacyjne → Pozycje paska**: dodaj do pięciu pozycji, otwórz pozycję i wybierz encję, nazwę, rodzaj ikony, rozmiary oraz kolory. Pusta nazwa korzysta z nazwy HA. Kolejność listy odpowiada kolejności wyświetlania. W MDI działa standardowa wyszukiwarka KS. Własne ikony nadal mają automatyczne warianty otwarte/zamknięte.
- **Widoczność paska**: Zawsze, Gdy dowolna encja jest aktywna lub Wyłączony. Tryb warunkowy pokazuje cały pasek, również pozycje nieaktywne.
- **Położenie paska**: Po lewej albo Na dole.
- **Motyw**: Wyłączony, Złote ozdoby albo Złote ozdoby i śnieg. Bez kalendarza i harmonogramu.

Zapisanie formularza listy stosuje zmiany. Usunięcie wszystkich pozycji pozostawia listę pustą także po restarcie. Nazwy mogą zawierać średniki i pionowe kreski.

## Zgodność i kopia wcześniejszych ustawień

„Sposób konfiguracji → Poprzedni format” pokazuje zachowane pola z 1.8.3. To kopia poprzedniej konfiguracji, nie bieżący eksport formularzy. Przełączenie z powrotem na „Formularze” przywraca nową listę. Ponowne wybranie „Automatyczne przeniesienie” zastępuje nową listę i ustawienia paska/motywu danymi z poprzedniego formatu. Nie wybieraj go ponownie, jeśli chcesz zachować późniejsze zmiany formularzy.

Starsze KS powinny pozostać przy 1.8.3. Nie odinstalowuj pluginu przed aktualizacją: odinstalowanie usuwa jego ustawienia.

## Wydajność

Ten etap zmienia ustawienia i ich interpretację, zachowując istniejący renderer HTML, scalanie zdarzeń HA i dekoracje. Nie przenosi wygaszacza na widok natywny i nie deklaruje naprawy pamięci WebView. Motywy i śnieg działają jak w 1.8.3.
