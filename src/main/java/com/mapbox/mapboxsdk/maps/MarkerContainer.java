package com.mapbox.mapboxsdk.maps;

import android.graphics.RectF;
import com.mapbox.mapboxsdk.annotations.Annotation;
import com.mapbox.mapboxsdk.annotations.BaseMarkerOptions;
import com.mapbox.mapboxsdk.annotations.Marker;
import java.util.ArrayList;
import java.util.List;
import p000X.AnonymousClass001;
import p000X.AnonymousClass033;
import p000X.C18N;

/* loaded from: classes10.dex */
public class MarkerContainer implements Markers {
    public final AnonymousClass033 annotations;
    public final IconManager iconManager;
    public final NativeMap nativeMapView;

    public MarkerContainer(NativeMap nativeMap, AnonymousClass033 anonymousClass033, IconManager iconManager) {
        this.nativeMapView = nativeMap;
        this.annotations = anonymousClass033;
        this.iconManager = iconManager;
    }

    private void ensureIconLoaded(Marker marker, MapboxMap mapboxMap) {
        this.iconManager.ensureIconLoaded(marker, mapboxMap);
    }

    private List obtainAnnotations() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int i = 0;
        while (true) {
            AnonymousClass033 anonymousClass033 = this.annotations;
            if (i >= anonymousClass033.A01()) {
                return arrayListA0t;
            }
            arrayListA0t.add(anonymousClass033.A06(anonymousClass033.A03(i)));
            i++;
        }
    }

    private Marker prepareMarker(BaseMarkerOptions baseMarkerOptions) {
        Marker marker = baseMarkerOptions.getMarker();
        marker.setTopOffsetPixels(this.iconManager.getTopOffsetPixelsForIcon(this.iconManager.loadIconForMarker(marker)));
        return marker;
    }

    @Override // com.mapbox.mapboxsdk.maps.Markers
    public List addBy(List list, MapboxMap mapboxMap) {
        int size = list.size();
        ArrayList arrayListA0u = AnonymousClass001.A0u(size);
        if (this.nativeMapView != null && size > 0) {
            int i = 0;
            do {
                arrayListA0u.add(prepareMarker((BaseMarkerOptions) list.get(i)));
                i++;
            } while (i < size);
            if (arrayListA0u.size() > 0) {
                long[] jArrAddMarkers = this.nativeMapView.addMarkers(arrayListA0u);
                for (int i2 = 0; i2 < jArrAddMarkers.length; i2++) {
                    Marker marker = (Marker) arrayListA0u.get(i2);
                    marker.setMapboxMap(mapboxMap);
                    marker.setId(jArrAddMarkers[i2]);
                    this.annotations.A0D(jArrAddMarkers[i2], marker);
                }
            }
        }
        return arrayListA0u;
    }

    @Override // com.mapbox.mapboxsdk.maps.Markers
    public List obtainAll() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int i = 0;
        while (true) {
            AnonymousClass033 anonymousClass033 = this.annotations;
            if (i >= anonymousClass033.A01()) {
                return arrayListA0t;
            }
            Object objA06 = anonymousClass033.A06(anonymousClass033.A03(i));
            if (objA06 instanceof Marker) {
                arrayListA0t.add(objA06);
            }
            i++;
        }
    }

    @Override // com.mapbox.mapboxsdk.maps.Markers
    public List obtainAllIn(RectF rectF) {
        long[] jArrQueryPointAnnotations = this.nativeMapView.queryPointAnnotations(this.nativeMapView.getDensityDependantRectangle(rectF));
        int length = jArrQueryPointAnnotations.length;
        ArrayList arrayListA0u = AnonymousClass001.A0u(length);
        for (long j : jArrQueryPointAnnotations) {
            C18N.A1R(arrayListA0u, j);
        }
        ArrayList arrayListA0u2 = AnonymousClass001.A0u(length);
        List listObtainAnnotations = obtainAnnotations();
        int size = listObtainAnnotations.size();
        for (int i = 0; i < size; i++) {
            Annotation annotation = (Annotation) listObtainAnnotations.get(i);
            if ((annotation instanceof Marker) && arrayListA0u.contains(Long.valueOf(annotation.getId()))) {
                arrayListA0u2.add(annotation);
            }
        }
        return AnonymousClass001.A0v(arrayListA0u2);
    }

    @Override // com.mapbox.mapboxsdk.maps.Markers
    public void reload() {
        this.iconManager.reloadIcons();
        int iA01 = this.annotations.A01();
        for (int i = 0; i < iA01; i++) {
            Marker marker = (Annotation) this.annotations.A06(i);
            if (marker instanceof Marker) {
                Marker marker2 = marker;
                this.nativeMapView.removeAnnotation(marker.getId());
                marker2.setId(this.nativeMapView.addMarker(marker2));
            }
        }
    }

    @Override // com.mapbox.mapboxsdk.maps.Markers
    public void update(Marker marker, MapboxMap mapboxMap) {
        ensureIconLoaded(marker, mapboxMap);
        this.nativeMapView.updateMarker(marker);
        AnonymousClass033 anonymousClass033 = this.annotations;
        anonymousClass033.A0A(anonymousClass033.A02(marker.getId()), marker);
    }

    @Override // com.mapbox.mapboxsdk.maps.Markers
    public Marker addBy(BaseMarkerOptions baseMarkerOptions, MapboxMap mapboxMap) {
        long jAddMarker;
        Marker markerPrepareMarker = prepareMarker(baseMarkerOptions);
        NativeMap nativeMap = this.nativeMapView;
        if (nativeMap != null) {
            jAddMarker = nativeMap.addMarker(markerPrepareMarker);
        } else {
            jAddMarker = 0;
        }
        markerPrepareMarker.setMapboxMap(mapboxMap);
        markerPrepareMarker.setId(jAddMarker);
        this.annotations.A0D(jAddMarker, markerPrepareMarker);
        return markerPrepareMarker;
    }
}
