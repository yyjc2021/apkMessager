package p000X;

import com.facebook.graphservice.interfaces.Summary;

/* renamed from: X.HdL, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36791HdL {
    public final int A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final Summary A04;
    public final C4N1 A05;
    public final C152567Br A06;
    public final C36943Hft A07;
    public final Throwable A08;
    public final boolean A09;
    public final boolean A0A;

    public C36791HdL(Summary summary, C4N1 c4n1, C152567Br c152567Br, C36943Hft c36943Hft, Throwable th, int i, long j, long j2, long j3, boolean z, boolean z2) {
        this.A07 = c36943Hft;
        this.A00 = i;
        this.A02 = j;
        this.A01 = j2;
        this.A03 = j3;
        this.A09 = z;
        this.A04 = summary;
        this.A06 = c152567Br;
        this.A05 = c4n1;
        this.A0A = z2;
        this.A08 = th;
    }

    public static C36791HdL A00(C36791HdL c36791HdL, Throwable th) {
        C36943Hft c36943Hft = c36791HdL.A07;
        int i = c36791HdL.A00;
        long j = c36791HdL.A02;
        long j2 = c36791HdL.A01;
        boolean z = c36791HdL.A09;
        return new C36791HdL(c36791HdL.A04, c36791HdL.A05, c36791HdL.A06, c36943Hft, th, i, j, j2, j2, z, c36791HdL.A0A);
    }

    public boolean A01() {
        Summary summary;
        if (this.A03 != -1 || ((summary = this.A04) != null && summary.isNetworkComplete)) {
            return true;
        }
        return this.A09 ? this.A01 != -1 : this.A08 != null;
    }
}
