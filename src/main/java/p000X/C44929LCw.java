package p000X;

/* renamed from: X.LCw, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44929LCw implements InterfaceC75683dS, C48S {
    public long A00 = 0;
    public boolean A01 = false;
    public final MZe A02;

    public C44929LCw(MZe mZe) {
        this.A02 = mZe;
    }

    @Override // p000X.C48S
    public void Bli() {
        this.A01 = true;
    }

    @Override // p000X.InterfaceC75683dS
    public void CMt(long j, long j2) {
        if (this.A01) {
            return;
        }
        int i = (int) (j - this.A00);
        this.A00 = j;
        this.A02.A01(i);
    }

    @Override // p000X.C48S
    public void CcY(long j) {
        long jMax = Math.max(j - this.A00, 0L);
        this.A00 = j;
        this.A02.A01((int) jMax);
    }
}
