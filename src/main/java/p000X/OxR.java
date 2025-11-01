package p000X;

import android.os.Handler;

/* loaded from: classes10.dex */
public final class OxR extends R5S implements InterfaceC56152Rwr, InterfaceC56129RwU {
    public int A00;
    public Handler A01;
    public QEK A02;
    public C53874Qhl A03;
    public QYK A04;
    public InterfaceC55933Rsk A05;
    public InterfaceC56151Rwq A06;
    public InterfaceC55934Rsl A07;
    public C8F9 A08;
    public C53777Qau A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;

    @Override // p000X.InterfaceC56152Rwr
    public boolean A7B(C53777Qau c53777Qau) {
        C24750yX.A0G(c53777Qau, 0);
        this.A03.A06.AyT().A65(new R6H(this.A04, c53777Qau), 0);
        return false;
    }

    @Override // p000X.InterfaceC56152Rwr
    public /* synthetic */ boolean A7E(InterfaceC55687Rmo interfaceC55687Rmo, C53777Qau c53777Qau) {
        return A7B(c53777Qau);
    }

    @Override // p000X.InterfaceC56152Rwr
    public /* synthetic */ void A7O(QFS qfs) {
    }

    @Override // p000X.InterfaceC56152Rwr
    public void A7j(InterfaceC55688Rmp interfaceC55688Rmp) {
        C24750yX.A0G(interfaceC55688Rmp, 0);
        if (this.A08.A01(interfaceC55688Rmp)) {
            C53874Qhl c53874Qhl = this.A03;
            int i = c53874Qhl.A01;
            int i2 = c53874Qhl.A00;
            if (i <= 0 || i2 <= 0) {
                return;
            }
            interfaceC55688Rmp.CIt(i, i2, 0, 0);
        }
    }

    @Override // p000X.InterfaceC56152Rwr
    public InterfaceC56020RuQ BHK() {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC56152Rwr
    public /* synthetic */ QSH BNb() {
        return null;
    }

    @Override // p000X.InterfaceC56152Rwr
    public boolean BRu() {
        InterfaceC56156Rwv interfaceC56156Rwv = ((C51665OxI) this.A03.A06).A07.A00;
        if (interfaceC56156Rwv != null) {
            return interfaceC56156Rwv.BRv();
        }
        return false;
    }

    @Override // p000X.InterfaceC56152Rwr
    public boolean ClM() {
        return false;
    }

    @Override // p000X.InterfaceC56152Rwr
    public void CpK(C53777Qau c53777Qau) {
        C24750yX.A0G(c53777Qau, 0);
        this.A03.A06.AyT().Com(0, c53777Qau);
    }

    @Override // p000X.InterfaceC56152Rwr
    public void Cpd(InterfaceC55688Rmp interfaceC55688Rmp) {
        C24750yX.A0G(interfaceC55688Rmp, 0);
        this.A08.A02(interfaceC55688Rmp);
    }

    @Override // p000X.InterfaceC56152Rwr
    public void CyR(boolean z) {
    }

    @Override // p000X.InterfaceC56152Rwr
    public /* synthetic */ void D01(int i, int i2, Object obj) {
        throw AnonymousClass001.A0q("setInput not supported");
    }

    @Override // p000X.InterfaceC56152Rwr
    public void D06(int i, int i2, Object obj) {
        throw AnonymousClass001.A0q("setInput not supported");
    }

    @Override // p000X.InterfaceC56152Rwr
    public /* synthetic */ void D2G(Q6J q6j, Object obj) {
    }

    @Override // p000X.InterfaceC56152Rwr
    public void D3P(boolean z) {
        C53777Qau c53777Qau = this.A09;
        if (c53777Qau != null) {
            c53777Qau.A0D = z;
        }
    }

    @Override // p000X.InterfaceC56152Rwr
    public void D6R(InterfaceC55867RrL interfaceC55867RrL) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC56152Rwr
    public /* synthetic */ void D6S(boolean z) {
    }
}
