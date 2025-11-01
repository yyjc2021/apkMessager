package p000X;

import android.os.SystemClock;

/* renamed from: X.0E5, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0E5 {
    public static final C0E5 A03 = new C0E5();
    public volatile long A00;
    public volatile long A01;
    public volatile String A02;

    public void A00(boolean z) {
        this.A01 = SystemClock.elapsedRealtime();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z) {
            this.A00 = jCurrentTimeMillis;
        }
    }
}
