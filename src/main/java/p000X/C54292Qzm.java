package p000X;

/* renamed from: X.Qzm, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54292Qzm implements InterfaceC133076Ni {
    public long A00;
    public InterfaceC133076Ni A01;

    @Override // p000X.InterfaceC133076Ni
    public boolean BaO() {
        return this.A01.BaO();
    }

    @Override // p000X.InterfaceC133076Ni
    public void Bji() {
        this.A01.Bji();
    }

    @Override // p000X.InterfaceC133076Ni
    public int Cks(C6KI c6ki, C6KH c6kh, int i) {
        int iCks = this.A01.Cks(c6ki, c6kh, i);
        if (iCks == -4) {
            c6ki.A00 = Math.max(0L, c6ki.A00 + this.A00);
        }
        return iCks;
    }

    @Override // p000X.InterfaceC133076Ni
    public int DB4(long j) {
        return this.A01.DB4(j - this.A00);
    }
}
