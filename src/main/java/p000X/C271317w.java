package p000X;

import com.facebook.acra.anr.IANRDetector;

/* renamed from: X.17w */
/* loaded from: classes.dex */
public final class C271317w implements InterfaceC17040jX {

    /* renamed from: $t */
    public final int f62$t;
    public final Object A00;

    public C271317w(Object obj, int i) {
        this.f62$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC17040jX
    public void BR5(Thread thread, Throwable th) {
        if (this.f62$t != 0) {
            C24750yX.A0G(th, 0);
            C24750yX.A0G(thread, 0);
        } else {
            IANRDetector iANRDetector = C059903x.A0B;
            if (iANRDetector != null) {
                iANRDetector.pause();
            }
        }
    }
}
