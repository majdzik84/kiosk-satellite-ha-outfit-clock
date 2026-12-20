package pl.piotrek.kiosk;

import java.util.*;

/** Forms and the retained 1.8 configuration share the same rendering contract. */
final class ClockSettings {
    static final String FORMS="Formularze";
    static final String AUTO="Automatyczne przeniesienie";
    static final String[] SOURCES={"Automatycznie z HA","Ikona MDI","Brama przesuwna","Brama garażowa","Okno","Zamek"};
    static final String[] CUSTOM={"","","custom:gate-left","custom:garage","custom:window","custom:lock"};
    static boolean forms(Map<String,Object> settings) { return FORMS.equals(settings.get("configurationMode")); }
    static String text(Object value) { return value instanceof String ? (String)value : ""; }
    static String part(String[] row,int index,String fallback) { return row.length>index ? row[index] : fallback; }
    static Map<String,Object> migrate(Map<String,Object> source) {
        Map<String,Object> next=new LinkedHashMap<>(source);
        String layout=text(source.get("infoLayout")), theme="Wyłączony";
        if(layout.startsWith("theme=branch-snow;")) { theme="Złote narożniki ze śniegiem";layout=layout.substring(18); }
        else if(layout.startsWith("theme=christmas-snow;")) { theme="Złote ozdoby i śnieg";layout=layout.substring(21); }
        else if(layout.startsWith("theme=christmas;")) { theme="Złote ozdoby";layout=layout.substring(16); }
        String visibility="Zawsze";
        if(layout.startsWith("icons=off;")) {visibility="Wyłączony";layout=layout.substring(10);}
        else if(layout.startsWith("icons=active;")) {visibility="Gdy dowolna encja jest aktywna";layout=layout.substring(13);}
        String position="Na dole";
        if(layout.startsWith("layout=left;")) {position="Po lewej";layout=layout.substring(12);}
        else if(layout.startsWith("layout=bottom;")) layout=layout.substring(14);
        List<Map<String,Object>> items=new ArrayList<>();String[] rows=layout.split(";",-1);
        for(int i=1;i<=5;i++) {
            String entity=text(source.get("infoEntity"+i));if(entity.isEmpty()) continue;
            String[] row=part(rows,i-1,"").split("\\|",-1);
            Map<String,Object> item=new LinkedHashMap<>();item.put("entity",entity);item.put("name",part(row,0,""));
            String icon=part(row,3,"").trim();int kind=0;
            for(int j=2;j<CUSTOM.length;j++) if(CUSTOM[j].equals(icon)) kind=j;
            if(kind==0&&!icon.isEmpty()) kind=1;
            item.put("iconSource",SOURCES[kind]);item.put("icon",kind==1?(icon.startsWith("mdi:")?icon:"mdi:"+icon):"");
            item.put("iconSize",scale(part(row,1,"100")));item.put("textSize",scale(part(row,2,"100")));
            item.put("activeColor",color(part(row,4,""),"#FF4B4B"));item.put("inactiveColor",color(part(row,5,""),"#444444"));items.add(item);
        }
        next.put("infoItems",items);next.put("infoVisibility",visibility);next.put("infoPosition",position);
        next.put("christmasTheme",theme);next.put("configurationMode",FORMS);return next;
    }
    static double scale(Object value) {
        try {double n=Double.parseDouble(String.valueOf(value));return Double.isFinite(n)?Math.max(50,Math.min(200,Math.round(n/5)*5)):100;}
        catch(NumberFormatException ignored) {return 100;}
    }
    static String color(Object value,String fallback) {String s=text(value);return s.matches("#[0-9a-fA-F]{6}")?s.toUpperCase(Locale.ROOT):fallback;}
    static List<Map<?,?>> items(Map<String,Object> source) {
        List<Map<?,?>> result=new ArrayList<>();Object list=source.get("infoItems");
        if(list instanceof List) for(Object row:(List<?>)list) if(row instanceof Map && result.size()<5) result.add((Map<?,?>)row);
        return result;
    }
    static Map<String,Object> effective(Map<String,Object> source) {
        Map<String,Object> next=new LinkedHashMap<>(source);if(!forms(source)) return next;
        List<Map<?,?>> rows=items(source);
        for(int i=1;i<=5;i++) next.put("infoEntity"+i,i<=rows.size()?text(rows.get(i-1).get("entity")):"");
        String theme=text(source.get("christmasTheme")),visibility=text(source.get("infoVisibility"));
        String prefix=("Złote narożniki ze śniegiem".equals(theme)||"Gałązka i bombki ze śniegiem".equals(theme))?"theme=branch-snow;":
            "Złote ozdoby i śnieg".equals(theme)?"theme=christmas-snow;":("Złote ozdoby".equals(theme)?"theme=christmas;":"");
        prefix+="Wyłączony".equals(visibility)?"icons=off;":("Gdy dowolna encja jest aktywna".equals(visibility)?"icons=active;":"");
        next.put("infoLayout",prefix+("Na dole".equals(source.get("infoPosition"))?"layout=bottom;":"layout=left;"));return next;
    }
    static String[] row(Map<String,Object> source,int i,String[] legacy) {
        if(!forms(source)) return part(legacy,i-1,"").split("\\|",-1);
        List<Map<?,?>> items=items(source);if(i>items.size()) return new String[]{""};Map<?,?> row=items.get(i-1);
        String kind=text(row.get("iconSource")),icon="";
        if(SOURCES[1].equals(kind)) icon=text(row.get("icon"));
        for(int j=2;j<CUSTOM.length;j++) if(SOURCES[j].equals(kind)) icon=CUSTOM[j];
        return new String[]{text(row.get("name")),String.valueOf(scale(row.get("iconSize"))),String.valueOf(scale(row.get("textSize"))),icon,color(row.get("activeColor"),"#FF4B4B"),color(row.get("inactiveColor"),"#444444")};
    }
}
