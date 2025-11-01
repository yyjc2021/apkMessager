package p000X;

/* loaded from: classes10.dex */
public final class R89 implements InterfaceC55914RsG {
    public InterfaceC56020RuQ A00;
    public boolean A01;
    public final /* synthetic */ InterfaceC55914RsG A02;
    public final /* synthetic */ C53719QZa A03;
    public final /* synthetic */ C54043Qmt A04;

    public R89(InterfaceC55914RsG interfaceC55914RsG, C53719QZa c53719QZa, C54043Qmt c54043Qmt) {
        this.A04 = c54043Qmt;
        this.A03 = c53719QZa;
        this.A02 = interfaceC55914RsG;
        this.A01 = Boolean.TRUE.equals(c53719QZa.A00(C53719QZa.A05));
        this.A00 = QWR.A00(c54043Qmt);
    }

    @Override // p000X.InterfaceC55914RsG
    public void Btj() {
        if (this.A01) {
            this.A00.D3R(false);
        }
        this.A02.Btj();
    }

    @Override // p000X.InterfaceC55914RsG
    public void C3K(Exception exc) {
        if (this.A01) {
            this.A00.D3R(true);
        }
        this.A02.C3K(exc);
    }

    @Override // p000X.InterfaceC55914RsG
    public void CJu(C53732QZv c53732QZv) {
        if (this.A01) {
            this.A00.D3R(true);
        }
        this.A02.CJu(c53732QZv);
    }

    @Override // p000X.InterfaceC55914RsG
    public void CaR(C53732QZv c53732QZv) {
        this.A02.CaR(c53732QZv);
    }
}
