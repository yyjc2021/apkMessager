package p000X;

import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.R5d, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54421R5d implements InterfaceC22201AhZ {
    public final QuickPerformanceLogger A03 = (QuickPerformanceLogger) C272118f.A01(16494);
    public final C0M4 A00 = AbstractC93744aC.A0G();
    public final C0M4 A02 = C271818c.A00(65755);
    public final C0M4 A01 = C271818c.A00(16518);

    @Override // p000X.InterfaceC22201AhZ
    public C0NH Anz() {
        return (C0NH) this.A00.get();
    }

    @Override // p000X.InterfaceC22201AhZ
    public AwakeTimeSinceBootClock B0y() {
        return (AwakeTimeSinceBootClock) this.A02.get();
    }

    @Override // p000X.InterfaceC22201AhZ
    public QuickPerformanceLogger B8F() {
        return this.A03;
    }

    @Override // p000X.InterfaceC22201AhZ
    public InterfaceC12540aG BLc() {
        return (InterfaceC12540aG) this.A01.get();
    }
}
