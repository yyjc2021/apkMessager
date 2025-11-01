package p000X;

/* renamed from: X.28b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C477028b implements InterfaceC17960lN {
    public long A00;

    public final synchronized void A00(long j) {
        this.A00 = Math.max(j, this.A00);
    }

    @Override // p000X.InterfaceC17960lN
    public synchronized long now() {
        long jCurrentTimeMillis;
        jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.A00;
        if (jCurrentTimeMillis <= j) {
            jCurrentTimeMillis = j + 1;
            this.A00 = jCurrentTimeMillis;
        }
        return jCurrentTimeMillis;
    }
}
