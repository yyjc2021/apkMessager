package p000X;

/* loaded from: classes10.dex */
public final class R8A implements InterfaceC55914RsG {
    public C53732QZv A00;
    public C53732QZv A01;
    public C53732QZv A02;
    public C53732QZv A03;
    public boolean A04;
    public final /* synthetic */ InterfaceC55914RsG A05;
    public final /* synthetic */ C53974QkB A06;

    public R8A(InterfaceC55914RsG interfaceC55914RsG, C53974QkB c53974QkB) {
        this.A06 = c53974QkB;
        this.A05 = interfaceC55914RsG;
    }

    @Override // p000X.InterfaceC55914RsG
    public void Btj() {
        if (this.A04) {
            return;
        }
        this.A04 = true;
        this.A05.Btj();
    }

    @Override // p000X.InterfaceC55914RsG
    public void C3K(Exception exc) {
        this.A05.C3K(exc);
    }

    @Override // p000X.InterfaceC55914RsG
    public void CJu(C53732QZv c53732QZv) {
        C53732QZv c53732QZv2;
        if (AnonymousClass001.A01(c53732QZv.A00(C53732QZv.A0M)) == this.A06.A00) {
            this.A02 = c53732QZv;
        } else {
            this.A00 = c53732QZv;
        }
        C53732QZv c53732QZv3 = this.A02;
        if (c53732QZv3 == null || (c53732QZv2 = this.A00) == null) {
            return;
        }
        InterfaceC55914RsG interfaceC55914RsG = this.A05;
        C53731QZu c53731QZu = new C53731QZu(c53732QZv3);
        c53731QZu.A01(C53732QZv.A0S, c53732QZv2);
        interfaceC55914RsG.CJu(new C53732QZv(c53731QZu));
    }

    @Override // p000X.InterfaceC55914RsG
    public void CaR(C53732QZv c53732QZv) {
        C53732QZv c53732QZv2;
        if (AnonymousClass001.A01(c53732QZv.A00(C53732QZv.A0M)) == this.A06.A00) {
            this.A03 = c53732QZv;
        } else {
            this.A01 = c53732QZv;
        }
        C53732QZv c53732QZv3 = this.A03;
        if (c53732QZv3 == null || (c53732QZv2 = this.A01) == null) {
            return;
        }
        InterfaceC55914RsG interfaceC55914RsG = this.A05;
        C53731QZu c53731QZu = new C53731QZu(c53732QZv3);
        c53731QZu.A01(C53732QZv.A0S, c53732QZv2);
        interfaceC55914RsG.CaR(new C53732QZv(c53731QZu));
    }
}
