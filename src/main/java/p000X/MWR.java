package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes9.dex */
public final class MWR {
    public C47698Mmi A00;

    public boolean A00() {
        C48136MuO c48136MuO = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c48136MuO.A02;
        c1ye.A05("messaging.neue.nux.interactions.NeueNuxOnBackSpec", "shouldNavigate");
        try {
            if (!C48136MuO.A00(c48136MuO)) {
                c1ye.A00();
                return false;
            }
            atomicIntegerA15.getAndIncrement();
            c1ye.A04("messaging.neue.nux.interactions.mobile.impl.GoToLauncherImpl", "shouldNavigate");
            C18P.A18(c1ye);
            return true;
        } finally {
            c1ye.A00();
        }
    }
}
