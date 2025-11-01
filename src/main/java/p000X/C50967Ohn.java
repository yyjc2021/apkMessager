package p000X;

import android.os.SystemClock;
import java.util.List;

/* renamed from: X.Ohn */
/* loaded from: classes10.dex */
public final class C50967Ohn {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public C51141Okp A04;
    public C51141Okp A05;
    public C51141Okp A06;
    public final C50972Ohs A07;
    public final C53224Q7x A08;
    public final List A09 = AnonymousClass001.A0t();

    public C50967Ohn(C50972Ohs c50972Ohs, C53224Q7x c53224Q7x) {
        this.A07 = c50972Ohs;
        this.A08 = c53224Q7x;
        A00();
    }

    public final synchronized void A00() {
        this.A00 = 0;
        this.A01 = 0;
        this.A03 = 0L;
        this.A02 = -1L;
        this.A04 = null;
        this.A05 = null;
        this.A06 = null;
        this.A09.clear();
    }

    public final synchronized void A01() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.A02;
        if (j >= 0) {
            long j2 = jElapsedRealtime - j;
            if (j2 > 0) {
                this.A00++;
                if (j2 > 200) {
                    this.A01++;
                }
                this.A03 += j2;
                C51141Okp c51141Okp = new C51141Okp(j, j2);
                if (this.A04 == null) {
                    this.A04 = c51141Okp;
                }
                this.A05 = c51141Okp;
                C51141Okp c51141Okp2 = this.A06;
                if (c51141Okp2 == null || j2 > c51141Okp2.A00) {
                    this.A06 = c51141Okp;
                }
                this.A09.add(c51141Okp);
            }
        }
        this.A02 = -1L;
    }
}
