package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RIX implements InterfaceC56102Rvs {
    public InterfaceC55965RtN A00;

    @Override // p000X.InterfaceC56102Rvs
    public void AVT(C132756Mc c132756Mc) {
        C24750yX.A0G(c132756Mc, 0);
        this.A00.AVT(c132756Mc);
    }

    @Override // p000X.InterfaceC56102Rvs
    public /* synthetic */ void CtJ(C6OJ c6oj, int i) {
        CtK(c6oj, i, 0);
    }

    @Override // p000X.InterfaceC56102Rvs
    public void CtK(C6OJ c6oj, int i, int i2) {
        C24750yX.A0G(c6oj, 0);
        this.A00.CtK(c6oj, i, i2);
    }

    @Override // p000X.InterfaceC56102Rvs
    /* renamed from: CtP */
    public int CtI(InterfaceC55595RlI interfaceC55595RlI, int i, boolean z) {
        C24750yX.A0G(interfaceC55595RlI, 0);
        return this.A00.CtO(interfaceC55595RlI, i, 0, z);
    }

    @Override // p000X.InterfaceC56102Rvs
    public void CtU(C52826Pu5 c52826Pu5, int i, int i2, int i3, long j) {
        C133386Oo c133386Oo;
        if (c52826Pu5 != null) {
            int i4 = c52826Pu5.A01;
            byte[] bArr = c52826Pu5.A03;
            int i5 = c52826Pu5.A02;
            int i6 = c52826Pu5.A00;
            c133386Oo = new C133386Oo();
            c133386Oo.A01 = i4;
            c133386Oo.A03 = bArr;
            c133386Oo.A02 = i5;
            c133386Oo.A00 = i6;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c133386Oo = null;
        }
        this.A00.CtS(c133386Oo, i, i2, i3, j);
    }
}
