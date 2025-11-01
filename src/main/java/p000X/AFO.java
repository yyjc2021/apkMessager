package p000X;

import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.quicklog.QuickPerformanceLogger;

/* loaded from: classes5.dex */
public final class AFO implements InterfaceC22201AhZ {

    /* renamed from: $t */
    public final int f799$t;
    public final Object A00;
    public final Object A01;

    public AFO(Object obj, Object obj2, int i) {
        this.f799$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.InterfaceC22201AhZ
    public C0NH Anz() {
        return (C0NH) (this.f799$t != 0 ? C273418w.A0D(((C53916QiY) this.A01).A0C) : ((AAU) this.A00).A0T.get());
    }

    @Override // p000X.InterfaceC22201AhZ
    public AwakeTimeSinceBootClock B0y() {
        return (AwakeTimeSinceBootClock) (this.f799$t != 0 ? C273418w.A0D(((C53916QiY) this.A01).A08) : ((AAU) this.A00).A0K.get());
    }

    @Override // p000X.InterfaceC22201AhZ
    public QuickPerformanceLogger B8F() {
        return (QuickPerformanceLogger) (this.f799$t != 0 ? C273418w.A0D(((C53916QiY) this.A01).A0I) : ((AAU) this.A00).A0L.get());
    }

    @Override // p000X.InterfaceC22201AhZ
    public InterfaceC12540aG BLc() {
        return AbstractC93754aD.A0K();
    }
}
