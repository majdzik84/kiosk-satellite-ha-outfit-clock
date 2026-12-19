# 1.10.0 — gałązka i bombki ze śniegiem

Nowa opcja w **Motyw → Motyw świąteczny → Gałązka i bombki ze śniegiem**. Ozdoby są odwzorowaniem zaakceptowanej wizualizacji: świerk w prawym górnym rogu, dwie bombki ze statycznym cieniowaniem (szampańska i ciemnoczerwona) oraz delikatna zaspa na dole. Nie zawierają filtrów, animacji ani żądań sieciowych. Ruchomy jest tylko śnieg, z tymi samymi limitami co wcześniej: 24 płatki, do 20 odrysowań/s, mała bitmapa, pauza przy ukryciu i zwolnienie bitmapy przy zamknięciu. Ograniczenie ruchu w systemie wyłącza śnieg.

Aktualizuj bez odinstalowywania. Nie ma ponownej migracji formularzy z 1.9.0, a dotychczasowy wybór motywu pozostaje zachowany. Aby zobaczyć nowy, wybierz go w ustawieniach. Poprzednie motywy są nadal dostępne; nie ma harmonogramu.

Wymagany KS 2026.12.19+ i Android API 24+. Użytkownicy poprzedniego formatu mogą użyć prefiksu `theme=branch-snow;` lub zaktualizowanego konfiguratora offline. Normalna konfiguracja odbywa się w formularzach KS i Remote Admin.

Nowa grafika ładuje się lokalnie i jest osadzona w inline HTML. Dodaje niewielką stałą wielkość dokumentu. Nie gwarantujemy identycznego zużycia zasobów na wszystkich tabletach; długotrwały test urządzenia pozostaje konieczny przy problemach z WebView. Ten motyw nie jest poprawką wycieku pamięci hosta.
