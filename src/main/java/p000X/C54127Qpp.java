package p000X;

import android.media.Spatializer;

/* renamed from: X.Qpp */
/* loaded from: classes10.dex */
public final class C54127Qpp implements Spatializer.OnSpatializerStateChangedListener {
    public final /* synthetic */ QS2 A00;
    public final /* synthetic */ C6LD A01;

    public C54127Qpp(QS2 qs2, C6LD c6ld) {
        this.A00 = qs2;
        this.A01 = c6ld;
    }

    @Override // android.media.Spatializer.OnSpatializerStateChangedListener
    public void onSpatializerAvailableChanged(Spatializer spatializer, boolean z) {
        C6LD.A03(this.A01);
    }

    @Override // android.media.Spatializer.OnSpatializerStateChangedListener
    public void onSpatializerEnabledChanged(Spatializer spatializer, boolean z) {
        C6LD.A03(this.A01);
    }
}
