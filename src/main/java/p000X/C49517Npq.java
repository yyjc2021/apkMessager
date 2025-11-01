package p000X;

/* renamed from: X.Npq, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49517Npq implements InterfaceC75683dS {
    public long A00 = 0;
    public long A01 = 0;
    public final /* synthetic */ C48370N0n A02;

    public C49517Npq(C48370N0n c48370N0n) {
        this.A02 = c48370N0n;
    }

    @Override // p000X.InterfaceC75683dS
    public void CMt(long j, long j2) {
        C48370N0n c48370N0n = this.A02;
        long jA0E = C18P.A0E(c48370N0n.A06);
        long j3 = this.A00;
        if (j3 == 0) {
            this.A00 = jA0E;
            this.A01 = j;
        } else if ((100 * j) / j2 > 90.0d) {
            long j4 = jA0E - j3;
            if (j4 > 0) {
                c48370N0n.A02.A02((j - this.A01) / j4, -1L, -1L);
            }
        }
    }
}
