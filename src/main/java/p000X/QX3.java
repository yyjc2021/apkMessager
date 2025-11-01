package p000X;

import android.graphics.RectF;
import com.mapbox.geojson.Feature;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes10.dex */
public final class QX3 {
    public Pj1 A00;
    public C273418w A01;
    public String A02;
    public String A03;
    public String A04;
    public boolean A05;

    public static final Map A00(InterfaceC44620Kze interfaceC44620Kze, QX3 qx3) {
        if (qx3.A05) {
            return AnonymousClass001.A0w();
        }
        if (interfaceC44620Kze.Axr() != C0RG.A01) {
            return null;
        }
        MapboxMap mapboxMap = ((C54417R4z) interfaceC44620Kze).A04;
        C24750yX.A0C(mapboxMap);
        List<Feature> listQueryRenderedFeatures = mapboxMap.queryRenderedFeatures(new RectF(0.0f, 0.0f, r5.A02.getMeasuredWidth(), r5.A02.getMeasuredHeight()), new String[0]);
        C24750yX.A0C(listQueryRenderedFeatures);
        HashMap mapA0w = AnonymousClass001.A0w();
        for (Feature feature : listQueryRenderedFeatures) {
            String stringProperty = feature.getStringProperty("id");
            String stringProperty2 = feature.getStringProperty("layer");
            if (stringProperty != null && stringProperty2 != null) {
                Set setA0x = (Set) mapA0w.get(stringProperty2);
                if (setA0x == null) {
                    setA0x = AnonymousClass001.A0x();
                    mapA0w.put(stringProperty2, setA0x);
                }
                setA0x.add(stringProperty);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(C03S.A00(mapA0w.size()));
        Iterator itA10 = AnonymousClass001.A10(mapA0w);
        while (itA10.hasNext()) {
            Map.Entry entry = (Map.Entry) itA10.next();
            linkedHashMap.put(entry.getKey(), AbstractC12100Xa.A0m((Iterable) entry.getValue()));
        }
        return linkedHashMap;
    }

    public static void A01(C62112rg c62112rg, QX3 qx3, double d) {
        c62112rg.A7f("map_sessionid", qx3.A04);
        c62112rg.A7f("map_type", qx3.A03);
        c62112rg.A5q(qx3.A00, "surface");
        c62112rg.A7f("entry_point", qx3.A02);
        c62112rg.A5g("zoom_level", Double.valueOf(d));
    }
}
