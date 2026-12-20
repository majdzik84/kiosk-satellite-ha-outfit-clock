# 1.11.0 — złote narożniki ze śniegiem

Zatwierdzony wzór zastępuje motyw gałązki z bombkami: złoty ostrokrzew, iglaste gałązki i gwiazdki w czterech narożnikach oraz bombki w dwóch górnych. Wektorowa grafika zawiera same ozdoby; nie zawiera zegara, daty ani pogody z obrazu poglądowego. Te elementy nadal są aktualizowane przez plugin i zachowują ustawienia użytkownika.

## Aktualizacja i wybór

Wymaga KS 2026.12.19+ i Android API 24+. Zaktualizuj bez odinstalowywania. Jeśli wybrany był motyw gałązki, nowe narożniki pojawią się automatycznie; formularz otrzyma nazwę **Narożniki ze śniegiem**. Nowy wybór znajduje się pod **Motyw → Motyw świąteczny**. Stary wpis pozostaje tymczasowo aliasem dla zgodności i po wyborze przechodzi na nową nazwę. Pozostałe motywy nie zmieniają się.

Nie ma ponownego importu całej konfiguracji formularzy. Zmiana nazwy motywu zachowuje pozostałe zapisane wartości. Poprzedni format nadal używa `theme=branch-snow;`, który teraz pokazuje narożniki. Konfigurator offline ma zaktualizowany opis.

## Wydajność

Ozdoby to pojedynczy lokalny SVG, bez filtrów, animacji i żądań sieciowych. Śnieg pozostaje opcjonalny i działa jak dotychczas: 24 płatki, maksymalnie 20 odrysowań/s, ograniczona bitmapa, pauza w tle i sprzątanie przy zamknięciu. Długotrwałe zużycie pamięci wymaga testu na fizycznym tablecie; ta aktualizacja nie jest poprawką problemów WebView.
