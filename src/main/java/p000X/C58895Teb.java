package p000X;

import java.util.concurrent.TimeUnit;

/* renamed from: X.Teb */
/* loaded from: classes11.dex */
public final class C58895Teb implements InterfaceC09610Ls {
    public final /* synthetic */ C127495za A00;

    public C58895Teb(C127495za c127495za) {
        this.A00 = c127495za;
    }

    @Override // p000X.InterfaceC09610Ls
    public void C6z(long j) {
        C127495za c127495za = this.A00;
        long j2 = j - c127495za.A0D;
        if (j2 > 0) {
            c127495za.A09 += TimeUnit.NANOSECONDS.toMillis(j2);
            c127495za.A01 += Math.min(j2 / c127495za.A0D, 1000.0d);
        }
        long j3 = c127495za.A0B;
        if (j2 >= j3) {
            c127495za.A00 += Math.min(j2 / j3, 1000.0d);
        }
    }
}
