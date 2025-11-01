package p000X;

/* loaded from: classes10.dex */
public final class QX2 {
    public final long A00;
    public final long A01;
    public final long A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;

    public QX2() {
        this(3.0d, 5L, false, true, false);
    }

    public QX2(double d, long j, boolean z, boolean z2, boolean z3) {
        this.A03 = z;
        this.A01 = j;
        this.A04 = z2;
        this.A05 = z3;
        this.A02 = C09670Ly.A02(1000.0d * d);
        this.A00 = C09670Ly.A02((d / (j + 1)) * 1000.0d);
    }
}
