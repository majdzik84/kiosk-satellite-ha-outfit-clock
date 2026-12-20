# Historia zmian

## 1.11.1

- Usunięto stary wpis „Gałązka i bombki ze śniegiem” z listy motywów.
- Przy faktycznie widocznym lewym pasku dwa lewe narożniki przesuwają się za jego prawą krawędź. Bez paska wracają; prawe narożniki i rozmiar zegara nie zmieniają się.
- Przy bezpośredniej aktualizacji z 1.10.0 motyw należy wybrać jednorazowo; 1.11.0 zachowuje nową nazwę.

## 1.11.0

- Złote ostrokrzewy, gałązki świerku, gwiazdki i górne bombki w czterech narożnikach zastępują motyw gałązki z bombkami.
- Grafika wektorowa odwzorowuje zaakceptowane narożniki; zegar, data i pogoda nadal są rysowane przez plugin.
- Wybrany wcześniej motyw gałązki automatycznie otrzymuje nowy wygląd i nazwę „Narożniki ze śniegiem”.
- Ta sama animacja śniegu i limity. Pozostałe motywy i ustawienia pozostają zapisane.

## 1.10.0

- Nowy motyw „Gałązka i bombki ze śniegiem”: świerk, szampańska i ciemnoczerwona bombka oraz delikatny zarys śniegu na dole.
- Wygląd przeniesiony z zaakceptowanej wizualizacji, wszystkie dekoracje statyczne i lokalne.
- Ten sam ograniczony śnieg: 24 płatki, maksymalnie 20 odrysowań/s, pauza w tle i sprzątanie bitmapy.
- Zachowane poprzednie motywy, formularze i ustawienia. Bez harmonogramu.

## 1.9.0

- Konfiguracja nazw, ikon, rozmiarów i kolorów bezpośrednio w KioskSatellite i Remote Admin: lista do pięciu pozycji z możliwością zmiany kolejności.
- Wyszukiwarka MDI oraz wybór automatyczny lub własne ikony bramy, garażu, okna i zamka.
- Osobne pola widoczności paska, jego położenia i motywu świątecznego. Bez harmonogramu motywów.
- Jednorazowe przeniesienie wcześniejszych ustawień przy pierwszym uruchomieniu. Stare pola zachowane w trybie „Poprzedni format”.
- Wymaga KioskSatellite 2026.12.19+. Renderer HTML i wygląd z 1.8.3 pozostają bez zmian.

## 1.8.3 — 2026-12-16

- Subtelny, asymetryczny zestaw różnych gwiazdek, śnieżynek i punktów w prawym górnym rogu, inspirowany zdjęciem użytkownika.
- Statyczne złote cieniowanie gradientem; choinka bez zmian.
- Jaśniejsze i większe płatki śniegu, bez zwiększania liczby płatków i limitu klatek.

## 1.8.2 — 2026-12-16

- Kokardę zastąpiono gwiazdami różnej wielkości.
- Uproszczono dekorację do jednej dużej choinki w dolnym rogu i gwiazd wzdłuż górnej krawędzi. Usunięto małe choinki i linie krajobrazu.

## 1.8.1 — 2026-12-16

- Rozjaśniono złoto i zwiększono widoczność świątecznych ozdób.
- Kontury grubsze o 70%, choinki i kokarda większe o około 12–14%.
- Bez nowych animacji, filtrów ani zmian ustawień.

## 1.8.0 — 2026-12-16

- Opcjonalny motyw świąteczny: statyczne złote ozdoby albo ozdoby ze śniegiem. Domyślnie wyłączony.
- Śnieg: 24 płatki, maksymalnie 20 odrysowań/s, bitmapa do 144 tys. pikseli; pauza w tle i sprzątanie przy opuszczeniu strony. Respektuje ograniczenie animacji systemu.
- Wybór w konfiguratorze, zapisany w dotychczasowym polu: zachowane 20 ustawień i zgodność starych konfiguracji.

## 1.7.1 — 2026-10-08

- Tryb warunkowy pokazuje cały pasek ikon, również pozycje nieaktywne, gdy co najmniej jedna skonfigurowana encja jest aktywna, alarmowa lub w ruchu.
- Gdy wszystkie encje są nieaktywne, pasek znika, a zegar zajmuje pełną szerokość.
- Zachowana zgodność ustawienia `icons=active` z wersji 1.7.0.

## 1.7.0

- Dodano warunkowe pokazywanie ikon według stanu encji.

## 1.6.1

- Dodano możliwość ukrycia całego paska bez usuwania encji i konfiguracji wyglądu.

## 1.6.0

- Dodano lokalne ikony bramy garażowej, okna i zamka z wariantami stanów.
- Poprawiono wybieranie ikon w konfiguratorze.

## 1.5.x

- Dodano ikonę bramy przesuwnej otwieranej w lewo, z grubszym prawym słupkiem.
- Dodano wariant otwarty i zamknięty oraz grafitowy kolor stanu nieaktywnego.

## 1.4.0

- Dodano pionowy pasek po lewej i możliwość zachowania dolnego rzędu.
- Dodano nazwy, rozmiary i kolory ikon pięciu encji oraz konfigurator offline.

## Wcześniejsze wydania

- Zegar Outfit, polska data, pogoda i temperatura z Home Assistant.
- Osadzone czcionki i grafika oraz publikacja HTML przez `publishScreensaver`.
- Kropka jako separator dziesiętny temperatury i scalanie aktualizacji HA.

Poprawka białego błysku w aplikacji KioskSatellite jest osobną zmianą hosta; nie jest częścią wersji pluginu 1.7.1.
