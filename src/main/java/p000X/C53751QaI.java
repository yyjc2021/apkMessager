package p000X;

import android.os.SystemClock;
import androidx.media3.common.util.Util;

/* renamed from: X.QaI, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53751QaI {
    public long A00;
    public long A01;
    public C6K1 A02;
    public boolean A03;
    public final InterfaceC111315Jt A04;

    public C53751QaI(int i) {
        this.A04 = InterfaceC111315Jt.A00;
        this.A02 = C6K1.A03;
    }

    public synchronized long A00() {
        long jA0B;
        jA0B = this.A01;
        if (this.A03) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.A00;
            jA0B += this.A02.A01 == 1.0f ? Util.A0B(jElapsedRealtime) : jElapsedRealtime * r4.A02;
        }
        return jA0B;
    }

    public synchronized void A01(long j) {
        this.A01 = j;
        if (this.A03) {
            this.A00 = SystemClock.elapsedRealtime();
        }
    }

    public synchronized void A02(C6K1 c6k1) {
        if (this.A03) {
            A01(A00());
        }
        this.A02 = c6k1;
    }

    public C53751QaI() {
        this(0);
    }
}
