package p000X;

import com.mapbox.mapboxsdk.location.LocationComponentOptions;

/* renamed from: X.1Qh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C30881Qh implements C48F {
    public final C48F A00;

    public C30881Qh(C48F c48f) {
        this.A00 = c48f;
    }

    @Override // p000X.C48F
    public long BMa(InterfaceC09780Mr interfaceC09780Mr) {
        return Math.min(this.A00.BMa(interfaceC09780Mr), LocationComponentOptions.STALE_STATE_DELAY_MS);
    }

    @Override // p000X.C4I0
    public String getName() {
        return AbstractC10760Rg.A0Y(this.A00.getName(), LocationComponentOptions.STALE_STATE_DELAY_MS, ".capped_");
    }
}
