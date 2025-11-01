package p000X;

import android.os.Handler;

/* renamed from: X.A0z, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21068A0z {
    public Handler A02;
    public C205209oQ A03;
    public long A00 = 0;
    public long A01 = 0;
    public final Runnable A04 = new APB(this);

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r4v0 X.A0z) */
    public static synchronized void A00(C21068A0z c21068A0z) {
        synchronized (c21068A0z) {
            Handler handler = c21068A0z.A02;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            C8E9.A01(c21068A0z.A02, false, true);
            c21068A0z.A02 = null;
        }
    }
}
