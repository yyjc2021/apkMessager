package p000X;

import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;

/* renamed from: X.8Cu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C174508Cu {
    public final C177158Rg A00;

    public C174508Cu(C177158Rg c177158Rg) {
        C24750yX.A0G(c177158Rg, 1);
        this.A00 = c177158Rg;
    }

    public final int A00() {
        int i = C177158Rg.A00(this.A00).A00;
        if (i > 0) {
            return SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE / i;
        }
        AbstractC272018e.A05(66454);
        return 66;
    }
}
