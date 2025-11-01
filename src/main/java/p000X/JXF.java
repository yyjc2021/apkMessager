package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* loaded from: classes8.dex */
public final class JXF {
    public final Object A00;
    public volatile int A01;
    public volatile int A02;
    public volatile long A03;
    public volatile long A04;
    public volatile AnonymousClass476 A05;
    public volatile IEx A06;
    public volatile List A07;
    public volatile List A08;

    public /* synthetic */ JXF(AnonymousClass476 anonymousClass476, IEx iEx) {
        C17700kr c17700kr = C17700kr.A00;
        long jA04 = AbstractC49512Gc.A04(0, Integer.MAX_VALUE, 0, Integer.MAX_VALUE);
        long j = C2HK.A01;
        AbstractC165637oT.A1P(anonymousClass476, iEx, c17700kr);
        this.A05 = anonymousClass476;
        this.A06 = iEx;
        this.A07 = null;
        this.A08 = c17700kr;
        this.A01 = -1;
        this.A02 = -1;
        this.A03 = jA04;
        this.A04 = j;
        this.A00 = AnonymousClass001.A0S();
    }

    @NeverInline
    public final JU9 A00() {
        AnonymousClass476 anonymousClass476 = this.A05;
        long j = this.A03;
        long j2 = this.A04;
        return new JU9(anonymousClass476, this.A06.A07, this.A08, this.A01, j, j2, AnonymousClass001.A1P(this.A06.A03, 1), this.A06.A0A);
    }
}
