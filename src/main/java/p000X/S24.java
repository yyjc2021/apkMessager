package p000X;

/* loaded from: classes11.dex */
public final class S24 implements InterfaceC09610Ls {
    public final /* synthetic */ S23 A00;

    public S24(S23 s23) {
        this.A00 = s23;
    }

    @Override // p000X.InterfaceC09610Ls
    public void C6z(long j) {
        S23 s23 = this.A00;
        double d = s23.A06;
        long jMax = (long) Math.max(Math.round(j / d), 1.0d);
        long jMin = (long) Math.min(jMax - 1, 100.0d);
        double d2 = jMin;
        s23.A02 += d2;
        if (jMin > 2) {
            s23.A01 += d2 / 2.0d;
        }
        if (jMin > 4) {
            s23.A00 += d2 / 4.0d;
        }
        s23.A03 = (long) (s23.A03 + (d * jMax));
    }
}
