package p000X;

import com.facebook.common.time.RealtimeSinceBootClock;
import java.util.Map;

/* renamed from: X.3Q3, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3Q3 implements InterfaceC56076RvQ {
    public final C273418w A00 = C273518x.A00(66303);

    @Override // p000X.InterfaceC56076RvQ
    public void logEvent(String str, Map map) {
        boolean zA0V = C24750yX.A0V(str, map);
        C63082tI c63082tIA02 = C1MV.A02((C1MV) C273418w.A0D(this.A00), C0RG.A00, null, str, zA0V);
        C24750yX.A0C(c63082tIA02);
        if (c63082tIA02.A0F()) {
            c63082tIA02.A0D("pigeon_reserved_keyword_module", "composer");
            c63082tIA02.A0E(map);
            c63082tIA02.A09();
        }
    }

    @Override // p000X.InterfaceC56076RvQ
    public long now() {
        return RealtimeSinceBootClock.A00.now();
    }
}
