package pl.piotrek.kiosk;
import java.util.*;

/** Migration must preserve sparse slots, off/conditional rail and custom glyphs. */
final class ClockSettingsTest {
    static void run() {
        Map<String,Object> old=new LinkedHashMap<>();
        old.put("temperatureEntity","sensor.temperature");old.put("clockColor","#ABCDEF");
        old.put("infoEntity2","cover.gate");old.put("infoEntity5","lock.front");
        old.put("configurationMode",ClockSettings.AUTO);
        old.put("infoLayout","theme=christmas-snow;icons=active;layout=left;;Brama|120|85|custom:gate-left|#123456|#444444;;;Wejście|100|100|mdi:lock|#FF0000|#112233");
        Map<String,Object> migrated=ClockSettings.migrate(old);
        assert migrated.get("clockColor").equals("#ABCDEF");
        assert migrated.get("infoEntity2").equals("cover.gate") : "legacy backup lost";
        assert migrated.get("christmasTheme").equals("Złote ozdoby i śnieg");
        assert migrated.get("infoVisibility").equals("Gdy dowolna encja jest aktywna");
        assert ClockSettings.items(migrated).size()==2;
        Map<String,Object> effective=ClockSettings.effective(migrated);
        assert effective.get("infoEntity1").equals("cover.gate");assert effective.get("infoEntity2").equals("lock.front");
        String[] row=ClockSettings.row(effective,1,new String[0]);
        assert row[0].equals("Brama");assert row[1].equals("120.0");assert row[2].equals("85.0");
        assert row[3].equals("custom:gate-left");assert row[4].equals("#123456");
        ClockPluginTest.Host host=new ClockPluginTest.Host();ClockPlugin plugin=new ClockPlugin();host.plugin=plugin;
        plugin.start(host,old);
        assert host.saves==1;assert ClockSettings.forms(host.saved);
        assert host.subscriptions.contains("ha.entity.cover.gate");assert host.subscriptions.contains("ha.entity.lock.front");
        assert host.data.get("christmasTheme").equals("christmas-snow");
        Map<String,Object> forms=new LinkedHashMap<>(host.saved);
        List<Map<String,Object>> rows=new ArrayList<>();Map<String,Object> first=new LinkedHashMap<>();
        first.put("entity","binary_sensor.window");first.put("name","Okno; pokój | północ");
        first.put("iconSource","Okno");first.put("iconSize",150);first.put("textSize",80);
        first.put("activeColor","#00FF00");first.put("inactiveColor","#333333");rows.add(first);forms.put("infoItems",rows);
        forms.put("infoVisibility","Zawsze");forms.put("christmasTheme","Wyłączony");plugin.configure(forms);
        assert host.saves==1 : "migration repeated";
        assert !host.subscriptions.contains("ha.entity.cover.gate");
        assert host.subscriptions.contains("ha.entity.binary_sensor.window");
        plugin.onEvent("ks.ha.entity.binary_sensor.window",ClockPluginTest.snapshot("available","on"));plugin.configure(forms);
        assert host.data.get("info1Name").equals("Okno; pokój | północ");
        assert host.data.get("info1CustomSvg").equals(CustomIcons.svg("custom:window",true));
        assert host.data.get("info1ActiveColor").equals("#00FF00");assert host.data.get("info1IconSize").equals(150.0);
        forms.put("infoItems",Collections.emptyList());plugin.configure(forms);
        assert host.data.get("info1Visible").equals(false);assert !host.subscriptions.contains("ha.entity.binary_sensor.window");
        plugin.stop();
        host=new ClockPluginTest.Host();plugin=new ClockPlugin();host.plugin=plugin;plugin.start(host,forms);
        assert host.saves==0;assert host.data.get("info1Visible").equals(false) : "empty list repopulated on restart";plugin.stop();
        Map<String,Object> previous=new LinkedHashMap<>(forms);
        previous.put("christmasTheme","Gałązka i bombki ze śniegiem");
        host=new ClockPluginTest.Host();plugin=new ClockPlugin();host.plugin=plugin;plugin.start(host,previous);
        assert host.saves==1;assert host.saved.get("christmasTheme").equals("Narożniki ze śniegiem");
        assert host.data.get("christmasTheme").equals("branch-snow");
        plugin.configure(host.saved);assert host.saves==1 : "theme rename repeated";plugin.stop();
        for(String layout:Arrays.asList("icons=off;layout=bottom;","layout=left;","theme=christmas;layout=left;","theme=branch-snow;layout=left;")) {
            old.put("infoLayout",layout);migrated=ClockSettings.migrate(old);
            assert ClockSettings.effective(migrated).get("infoLayout").equals(layout);
        }
        System.out.println("PASS: native forms, one-time migration, sparse slots, custom icons, separators, clearing and restart");
    }
}
