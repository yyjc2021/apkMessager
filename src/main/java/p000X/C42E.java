package p000X;

import android.os.Build;

/* renamed from: X.42E, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C42E {
    public final InterfaceC12540aG A00;

    public C42E(InterfaceC12540aG interfaceC12540aG) {
        this.A00 = interfaceC12540aG;
    }

    public void A00(int i, int i2, int i3, int i4) {
        Integer numValueOf = Integer.valueOf(i);
        Integer numValueOf2 = Integer.valueOf(i2);
        Integer numValueOf3 = Integer.valueOf(i3);
        Integer numValueOf4 = Integer.valueOf(i4);
        C62112rg c62112rgA0A = C18O.A0A(this.A00, "wifi_scan_collection_stats");
        if (c62112rgA0A.isSampled()) {
            int i5 = Build.VERSION.SDK_INT;
            c62112rgA0A.A69("age_sec", numValueOf);
            c62112rgA0A.A69("scan_timestamp_sec", numValueOf2);
            c62112rgA0A.A69("wifi_ap_count", numValueOf3);
            c62112rgA0A.A69("wifi_ap_count_filtered", numValueOf4);
            c62112rgA0A.A69("android_api_level", Integer.valueOf(i5));
            c62112rgA0A.Beo();
        }
    }
}
