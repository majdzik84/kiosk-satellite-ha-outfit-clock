# 1.11.1 — narożniki i boczny pasek

W menu pozostaje nazwa **Narożniki ze śniegiem**. Stary wpis gałązki został usunięty.

Przy faktycznie widocznym lewym pasku encji dwa lewe narożniki przesuwają się za jego prawą krawędź, z niewielkim odstępem. Po zniknięciu paska wracają. Prawe narożniki pozostają widoczne. Układ nie dodaje odstępu, nie zmienia wielkości zegara i nie uruchamia dodatkowej animacji. Dotyczy również opcji pokazywania całego paska dopiero po aktywacji encji.

Wymaga KioskSatellite 2026.12.19+ i Android API 24+. Aktualizuj bez odinstalowywania. Wybór motywu z 1.11.0 jest zachowany. Bezpośrednio z 1.10.0 wybierz jednorazowo **Motyw → Motyw świąteczny → Narożniki ze śniegiem**: KioskSatellite przy aktualizacji usuwa zapisane wartości, których nowy select już nie oferuje. Pozostałe ustawienia pozostają.

Zweryfikowano testami renderera warianty: przesunięcie za widoczny lewy pasek, brak paska, pasek na dole oraz dotychczasowe zachowanie śniegu. Testy logiki pluginu i budowanie paczki również przechodzą.
