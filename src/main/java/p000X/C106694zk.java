package p000X;

/* renamed from: X.4zk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C106694zk {
    public double A00;
    public long A01;
    public final int A02;
    public final long A03;
    public final InterfaceC17960lN A04;

    public C106694zk(InterfaceC17960lN interfaceC17960lN, int i, long j) {
        C24750yX.A0G(interfaceC17960lN, 1);
        this.A04 = interfaceC17960lN;
        this.A02 = i;
        this.A03 = j;
        this.A00 = i;
    }

    public synchronized boolean A00() {
        boolean z;
        long jNow = this.A04.now();
        long j = jNow - this.A01;
        this.A01 = jNow;
        double d = this.A02;
        double d2 = this.A00 + (j * (d / this.A03));
        this.A00 = d2;
        if (d2 > d) {
            this.A00 = d;
            d2 = d;
        }
        if (d2 < 1.0d) {
            z = false;
        } else {
            this.A00 = d2 - 1.0d;
            z = true;
        }
        return z;
    }
}
