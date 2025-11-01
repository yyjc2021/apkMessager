package p000X;

/* renamed from: X.Qzr, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54297Qzr implements InterfaceC133076Ni {
    public boolean A00;
    public final int A01;
    public final C54301Qzv A02;
    public final C133216Nw A03;
    public final /* synthetic */ C54301Qzv A04;

    public C54297Qzr(C133216Nw c133216Nw, C54301Qzv c54301Qzv, C54301Qzv c54301Qzv2, int i) {
        this.A04 = c54301Qzv;
        this.A02 = c54301Qzv2;
        this.A03 = c133216Nw;
        this.A01 = i;
    }

    private void A00() {
        if (this.A00) {
            return;
        }
        C54301Qzv c54301Qzv = this.A04;
        C6N1 c6n1 = c54301Qzv.A07;
        int[] iArr = c54301Qzv.A0S;
        int i = this.A01;
        c6n1.A05(c54301Qzv.A0T[i], null, iArr[i], 0, c54301Qzv.A02);
        this.A00 = true;
    }

    @Override // p000X.InterfaceC133076Ni
    public boolean BaO() {
        C54301Qzv c54301Qzv = this.A04;
        return !c54301Qzv.A04() && this.A03.A0G(c54301Qzv.A0P);
    }

    @Override // p000X.InterfaceC133076Ni
    public void Bji() {
    }

    @Override // p000X.InterfaceC133076Ni
    public int Cks(C6KI c6ki, C6KH c6kh, int i) {
        C54301Qzv c54301Qzv = this.A04;
        if (c54301Qzv.A04()) {
            return -3;
        }
        A00();
        return this.A03.A05(c6ki, c6kh, i, c54301Qzv.A0P);
    }

    @Override // p000X.InterfaceC133076Ni
    public int DB4(long j) {
        C54301Qzv c54301Qzv = this.A04;
        if (c54301Qzv.A04()) {
            return 0;
        }
        C133216Nw c133216Nw = this.A03;
        int iA04 = c133216Nw.A04(j, c54301Qzv.A0P);
        c133216Nw.A0D(iA04);
        if (iA04 <= 0) {
            return iA04;
        }
        A00();
        return iA04;
    }
}
