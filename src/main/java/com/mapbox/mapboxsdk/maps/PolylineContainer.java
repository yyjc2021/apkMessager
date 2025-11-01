package com.mapbox.mapboxsdk.maps;

import com.mapbox.mapboxsdk.annotations.Polyline;
import com.mapbox.mapboxsdk.annotations.PolylineOptions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AnonymousClass001;
import p000X.AnonymousClass033;

/* loaded from: classes10.dex */
public class PolylineContainer implements Polylines {
    public final AnonymousClass033 annotations;
    public final NativeMap nativeMap;

    public PolylineContainer(NativeMap nativeMap, AnonymousClass033 anonymousClass033) {
        this.nativeMap = nativeMap;
        this.annotations = anonymousClass033;
    }

    @Override // com.mapbox.mapboxsdk.maps.Polylines
    public List addBy(List list, MapboxMap mapboxMap) {
        int size = list.size();
        ArrayList arrayListA0u = AnonymousClass001.A0u(size);
        if (this.nativeMap != null && size > 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Polyline polyline = ((PolylineOptions) it.next()).getPolyline();
                if (!polyline.getPoints().isEmpty()) {
                    arrayListA0u.add(polyline);
                }
            }
            long[] jArrAddPolylines = this.nativeMap.addPolylines(arrayListA0u);
            for (int i = 0; i < jArrAddPolylines.length; i++) {
                Polyline polyline2 = (Polyline) arrayListA0u.get(i);
                polyline2.setMapboxMap(mapboxMap);
                polyline2.setId(jArrAddPolylines[i]);
                this.annotations.A0D(jArrAddPolylines[i], polyline2);
            }
        }
        return arrayListA0u;
    }

    @Override // com.mapbox.mapboxsdk.maps.Polylines
    public List obtainAll() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int i = 0;
        while (true) {
            AnonymousClass033 anonymousClass033 = this.annotations;
            if (i >= anonymousClass033.A01()) {
                return arrayListA0t;
            }
            Object objA06 = anonymousClass033.A06(anonymousClass033.A03(i));
            if (objA06 instanceof Polyline) {
                arrayListA0t.add(objA06);
            }
            i++;
        }
    }

    @Override // com.mapbox.mapboxsdk.maps.Polylines
    public void update(Polyline polyline) {
        this.nativeMap.updatePolyline(polyline);
        AnonymousClass033 anonymousClass033 = this.annotations;
        anonymousClass033.A0A(anonymousClass033.A02(polyline.getId()), polyline);
    }

    @Override // com.mapbox.mapboxsdk.maps.Polylines
    public Polyline addBy(PolylineOptions polylineOptions, MapboxMap mapboxMap) {
        long jAddPolyline;
        Polyline polyline = polylineOptions.getPolyline();
        if (!polyline.getPoints().isEmpty()) {
            NativeMap nativeMap = this.nativeMap;
            if (nativeMap != null) {
                jAddPolyline = nativeMap.addPolyline(polyline);
            } else {
                jAddPolyline = 0;
            }
            polyline.setMapboxMap(mapboxMap);
            polyline.setId(jAddPolyline);
            this.annotations.A0D(jAddPolyline, polyline);
        }
        return polyline;
    }
}
