package p000X;

import com.mapbox.mapboxsdk.location.LocationComponentOptions;

/* renamed from: X.2dZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C55282dZ implements C48F {
    public final long A00;
    public final C48F A01 = new C1QV();

    public C55282dZ(long j) {
        this.A00 = j;
    }

    @Override // p000X.C48F
    public long BMa(InterfaceC09780Mr interfaceC09780Mr) {
        long jBMa = this.A01.BMa(interfaceC09780Mr);
        if (jBMa > LocationComponentOptions.STALE_STATE_DELAY_MS) {
            jBMa = LocationComponentOptions.STALE_STATE_DELAY_MS;
        }
        if (jBMa >= this.A00) {
            return jBMa;
        }
        return 0L;
    }

    @Override // p000X.C4I0
    public String getName() {
        return AbstractC10760Rg.A0X("durations_more_than_", this.A00, "_capped");
    }
}
