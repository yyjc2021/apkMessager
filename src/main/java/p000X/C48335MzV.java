package p000X;

import android.os.SystemClock;

/* renamed from: X.MzV, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48335MzV {
    public long A00;
    public long A02 = -1;
    public long A01 = -1;

    public final long A00() {
        long j = this.A01;
        if (j != -1) {
            return (SystemClock.elapsedRealtime() - j) - this.A00;
        }
        return 0L;
    }
}
