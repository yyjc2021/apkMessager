package com.mapbox.mapboxsdk.maps;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;
import p000X.AnonymousClass001;
import p000X.AnonymousClass033;

/* loaded from: classes10.dex */
public class ShapeAnnotationContainer implements ShapeAnnotations {
    public final AnonymousClass033 annotations;
    public final NativeMap nativeMapView;

    public ShapeAnnotationContainer(NativeMap nativeMap, AnonymousClass033 anonymousClass033) {
        this.nativeMapView = nativeMap;
        this.annotations = anonymousClass033;
    }

    private List getAnnotationsFromIds(long[] jArr) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (long j : jArr) {
            Object objA06 = this.annotations.A06(j);
            if (objA06 != null) {
                arrayListA0t.add(objA06);
            }
        }
        return arrayListA0t;
    }

    @Override // com.mapbox.mapboxsdk.maps.ShapeAnnotations
    public List obtainAllIn(RectF rectF) {
        return getAnnotationsFromIds(this.nativeMapView.queryShapeAnnotations(this.nativeMapView.getDensityDependantRectangle(rectF)));
    }
}
