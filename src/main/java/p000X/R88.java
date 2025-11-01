package p000X;

/* loaded from: classes10.dex */
public final class R88 implements InterfaceC55914RsG {

    /* renamed from: $t */
    public final int f3176$t;
    public final Object A00;
    public final Object A01;

    public R88(Object obj, Object obj2, int i) {
        this.f3176$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.InterfaceC55914RsG
    public void Btj() {
        if (this.f3176$t != 0) {
            ((InterfaceC55914RsG) this.A01).Btj();
        } else {
            ((InterfaceC22157Agl) this.A01).Btj();
        }
    }

    @Override // p000X.InterfaceC55914RsG
    public void C3K(Exception exc) {
        switch (this.f3176$t) {
            case 0:
                ((R7O) this.A00).A05.A02();
                ((InterfaceC22157Agl) this.A01).BtW(new C51784P2p(AbstractC165597oP.A00(334), exc));
                return;
            case 1:
                QZf qZfA00 = C51678OxX.A00((C51678OxX) this.A00);
                if (qZfA00.A02) {
                    qZfA00.A00();
                    break;
                }
                break;
        }
        ((InterfaceC55914RsG) this.A01).C3K(exc);
    }

    @Override // p000X.InterfaceC55914RsG
    public void CJu(C53732QZv c53732QZv) {
        switch (this.f3176$t) {
            case 0:
                ((R7O) this.A00).A05.A02();
                boolean zA00 = C53841Qh7.A00();
                InterfaceC22295AjI interfaceC22295AjI = (InterfaceC22295AjI) this.A01;
                interfaceC22295AjI.Bte(zA00 ? C53841Qh7.A01() : (byte[]) c53732QZv.A01(C53732QZv.A0a));
                interfaceC22295AjI.Bta();
                return;
            case 1:
                QZf qZfA00 = C51678OxX.A00((C51678OxX) this.A00);
                if (qZfA00.A02) {
                    qZfA00.A00();
                    break;
                }
                break;
        }
        ((InterfaceC55914RsG) this.A01).CJu(c53732QZv);
    }

    @Override // p000X.InterfaceC55914RsG
    public void CaR(C53732QZv c53732QZv) {
        if (this.f3176$t != 0) {
            ((InterfaceC55914RsG) this.A01).CaR(c53732QZv);
        }
    }
}
