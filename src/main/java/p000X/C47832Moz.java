package p000X;

import android.os.PowerManager;

/* renamed from: X.Moz, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C47832Moz {
    public final N0z A00;

    public C47832Moz() {
        N0z n0z;
        C48090MtS c48090MtS = (C48090MtS) C272118f.A01(132532);
        synchronized (c48090MtS) {
            PowerManager.WakeLock wakeLockNewWakeLock = c48090MtS.A00.newWakeLock(1, "NNA_LIB");
            C0HQ.A02(wakeLockNewWakeLock, "NNA_LIB");
            n0z = new N0z(wakeLockNewWakeLock, c48090MtS);
            c48090MtS.A02.put(n0z.A08, n0z);
        }
        this.A00 = n0z;
    }
}
