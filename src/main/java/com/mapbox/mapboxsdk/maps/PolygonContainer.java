package com.mapbox.mapboxsdk.maps;

import com.mapbox.mapboxsdk.annotations.Polygon;
import com.mapbox.mapboxsdk.annotations.PolygonOptions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AnonymousClass001;
import p000X.AnonymousClass033;

/* loaded from: classes10.dex */
public class PolygonContainer implements Polygons {
    public final AnonymousClass033 annotations;
    public final NativeMap nativeMap;

    public PolygonContainer(NativeMap nativeMap, AnonymousClass033 anonymousClass033) {
        this.nativeMap = nativeMap;
        this.annotations = anonymousClass033;
    }

    @Override // com.mapbox.mapboxsdk.maps.Polygons
    public List addBy(List list, MapboxMap mapboxMap) {
        int size = list.size();
        ArrayList arrayListA0u = AnonymousClass001.A0u(size);
        if (this.nativeMap != null && size > 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Polygon polygon = ((PolygonOptions) it.next()).getPolygon();
                if (!polygon.getPoints().isEmpty()) {
                    arrayListA0u.add(polygon);
                }
            }
            long[] jArrAddPolygons = this.nativeMap.addPolygons(arrayListA0u);
            for (int i = 0; i < jArrAddPolygons.length; i++) {
                Polygon polygon2 = (Polygon) arrayListA0u.get(i);
                polygon2.setMapboxMap(mapboxMap);
                polygon2.setId(jArrAddPolygons[i]);
                this.annotations.A0D(jArrAddPolygons[i], polygon2);
            }
        }
        return arrayListA0u;
    }

    @Override // com.mapbox.mapboxsdk.maps.Polygons
    public List obtainAll() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int i = 0;
        while (true) {
            AnonymousClass033 anonymousClass033 = this.annotations;
            if (i >= anonymousClass033.A01()) {
                return arrayListA0t;
            }
            Object objA06 = anonymousClass033.A06(anonymousClass033.A03(i));
            if (objA06 instanceof Polygon) {
                arrayListA0t.add(objA06);
            }
            i++;
        }
    }

    @Override // com.mapbox.mapboxsdk.maps.Polygons
    public void update(Polygon polygon) {
        this.nativeMap.updatePolygon(polygon);
        AnonymousClass033 anonymousClass033 = this.annotations;
        anonymousClass033.A0A(anonymousClass033.A02(polygon.getId()), polygon);
    }

    @Override // com.mapbox.mapboxsdk.maps.Polygons
    public Polygon addBy(PolygonOptions polygonOptions, MapboxMap mapboxMap) {
        long jAddPolygon;
        Polygon polygon = polygonOptions.getPolygon();
        if (!polygon.getPoints().isEmpty()) {
            NativeMap nativeMap = this.nativeMap;
            if (nativeMap != null) {
                jAddPolygon = nativeMap.addPolygon(polygon);
            } else {
                jAddPolygon = 0;
            }
            polygon.setId(jAddPolygon);
            polygon.setMapboxMap(mapboxMap);
            this.annotations.A0D(jAddPolygon, polygon);
        }
        return polygon;
    }
}
