# 1.8.0 — Optional Christmas theme

Adds optional champagne-gold Christmas decorations based on the supplied design: trees, a ribbon and subtle stars.

Choose in the updated offline icon configurator:
- Off (default): existing clock, no decoration layer or snow animation.
- Gold decorations: static local SVG, no extra animation timer.
- Gold decorations and snow: 24 flakes, at most 20 redraws per second and a backing bitmap bounded to 144,000 pixels. Pauses when the document is hidden and releases the bitmap on page exit. Respects reduced-motion preferences.

## Enable the theme
1. Update the plugin to 1.8.0 without uninstalling it.
2. Download and open the new `konfigurator-ikon.html` from this release.
3. Paste your existing “Nazwy, ikony i wygląd pięciu pozycji” value into “Dotychczasowe ustawienia” and click “Wczytaj ustawienia”.
4. Select “Motyw świąteczny”, copy the result and paste it back into the same plugin setting in KioskSatellite.

Existing entity selections are retained. The manifest still has 20 settings for compatibility with older hosts. The theme is stored as a prefix in the existing layout setting. Do not paste the new theme prefix into an older plugin.

## Performance and validation
All assets remain local and embedded in the inline renderer. Static decorations add no continuous animation. Snow does require ongoing drawing; use the static option first on tablets with graphics memory problems. Long-running physical-device performance is not yet verified. This is not a fix for host/WebView memory leaks.

Java tests, renderer and configurator tests, ZIP/DEX integrity and package limits passed locally. GitHub Actions rebuilds and attaches the installable ZIP, checksum, manifest and configurator to this release.
