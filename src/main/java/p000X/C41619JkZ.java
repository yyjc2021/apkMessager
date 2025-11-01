package p000X;

import com.facebook.android.maps.model.LatLng;
import com.facebook.android.maps.model.LatLngBounds;

/* renamed from: X.JkZ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41619JkZ {
    public float A00;
    public int A01;
    public int A02;
    public LatLng A03;
    public LatLngBounds A04;

    public static C41619JkZ A00(LatLng latLng, float f) {
        C41619JkZ c41619JkZ = new C41619JkZ();
        c41619JkZ.A01 = 4;
        c41619JkZ.A03 = latLng;
        c41619JkZ.A00 = f;
        return c41619JkZ;
    }

    public static C41619JkZ A01(LatLngBounds latLngBounds, int i) {
        C41619JkZ c41619JkZ = new C41619JkZ();
        c41619JkZ.A01 = 2;
        c41619JkZ.A04 = latLngBounds;
        c41619JkZ.A02 = i;
        return c41619JkZ;
    }
}
