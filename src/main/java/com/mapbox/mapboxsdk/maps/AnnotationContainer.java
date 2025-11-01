package com.mapbox.mapboxsdk.maps;

import com.mapbox.mapboxsdk.annotations.Annotation;
import java.util.ArrayList;
import java.util.List;
import p000X.AnonymousClass001;
import p000X.AnonymousClass033;

/* loaded from: classes10.dex */
public class AnnotationContainer implements Annotations {
    public final AnonymousClass033 annotations;
    public final NativeMap nativeMap;

    public AnnotationContainer(NativeMap nativeMap, AnonymousClass033 anonymousClass033) {
        this.nativeMap = nativeMap;
        this.annotations = anonymousClass033;
    }

    private void removeNativeAnnotations(long[] jArr) {
        NativeMap nativeMap = this.nativeMap;
        if (nativeMap != null) {
            nativeMap.removeAnnotations(jArr);
        }
    }

    @Override // com.mapbox.mapboxsdk.maps.Annotations
    public List obtainAll() {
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

    @Override // com.mapbox.mapboxsdk.maps.Annotations
    public Annotation obtainBy(long j) {
        return (Annotation) this.annotations.A06(j);
    }

    @Override // com.mapbox.mapboxsdk.maps.Annotations
    public void removeAll() {
        int iA01 = this.annotations.A01();
        long[] jArr = new long[iA01];
        for (int i = 0; i < iA01; i++) {
            jArr[i] = this.annotations.A03(i);
        }
        removeNativeAnnotations(jArr);
        this.annotations.A08();
    }

    @Override // com.mapbox.mapboxsdk.maps.Annotations
    public void removeBy(List list) {
        int size = list.size();
        long[] jArr = new long[size];
        for (int i = 0; i < size; i++) {
            jArr[i] = ((Annotation) list.get(i)).getId();
        }
        removeNativeAnnotations(jArr);
        for (int i2 = 0; i2 < size; i2++) {
            this.annotations.A0B(jArr[i2]);
        }
    }

    @Override // com.mapbox.mapboxsdk.maps.Annotations
    public void removeBy(long j) {
        NativeMap nativeMap = this.nativeMap;
        if (nativeMap != null) {
            nativeMap.removeAnnotation(j);
        }
        this.annotations.A0B(j);
    }

    @Override // com.mapbox.mapboxsdk.maps.Annotations
    public void removeBy(Annotation annotation) {
        removeBy(annotation.getId());
    }
}
