package p000X;

import android.os.Handler;
import java.util.concurrent.TimeUnit;

/* renamed from: X.9zC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC210079zC {
    public static final void A00(C80113nm c80113nm, boolean z) {
        C59462ml c59462ml;
        C80023nd c80023ndA0u = AbstractC165607oQ.A0u(c80113nm);
        C24750yX.A0G(c80023ndA0u, 0);
        C8wJ c8wJ = (C8wJ) c80023ndA0u.A00(C8wJ.class);
        if (c8wJ == null) {
            c8wJ = new C8wJ(false, false);
        }
        if (c8wJ.A00 != z) {
            synchronized (AbstractC59452mj.A01) {
                c59462ml = AbstractC59452mj.A00;
            }
            if (z) {
                if (c59462ml != null) {
                    c59462ml.A00.pauseRtcQueue();
                }
                ((Handler) AbstractC272018e.A05(16396)).postDelayed(new RunnableC21529AQf(c80113nm), TimeUnit.SECONDS.toMillis(15L));
            } else if (c59462ml != null) {
                c59462ml.A00.resumeRtcQueue();
            }
            c80113nm.A00.invoke(new C23961BSy(z, 10));
        }
    }

    public static final void A01(C80113nm c80113nm, boolean z) {
        C80023nd c80023ndA0u = AbstractC165607oQ.A0u(c80113nm);
        C24750yX.A0G(c80023ndA0u, 0);
        C8wJ c8wJ = (C8wJ) c80023ndA0u.A00(C8wJ.class);
        if (c8wJ == null) {
            c8wJ = new C8wJ(false, false);
        }
        if (c8wJ.A01 != z) {
            ((C4GJ) AbstractC29061Hl.A06(c80113nm.A00(), 16585)).A09(new C58992TgP(2, c80113nm, z));
        }
    }
}
