package p000X;

import androidx.compose.p002ui.unit.Constraints;

/* renamed from: X.S5x, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56425S5x extends AbstractC58722TbZ implements UCY {
    public EnumC56736STt A00;
    public boolean A01;

    @Override // p000X.UCY
    public int Biy(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        return interfaceC60139UAf.Biw(i);
    }

    @Override // p000X.UCY
    public int Bj1(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        return this.A00 == EnumC56736STt.A03 ? interfaceC60139UAf.BkK(i) : interfaceC60139UAf.Biz(i);
    }

    @Override // p000X.UCY
    public final InterfaceC60141UAh Bjt(UCI uci, UCG ucg, long j) {
        EnumC56736STt enumC56736STt = this.A00;
        EnumC56736STt enumC56736STt2 = EnumC56736STt.A03;
        int iA00 = Constraints.A00(j);
        int iBkK = enumC56736STt == enumC56736STt2 ? uci.BkK(iA00) : uci.Biz(iA00);
        if (iBkK < 0) {
            iBkK = 0;
        }
        long jA06 = TVn.A06(iBkK, iBkK, 0, Integer.MAX_VALUE);
        if (this.A01) {
            jA06 = TVn.A09(j, jA06);
        }
        TUX tuxBju = uci.Bju(jA06);
        return UCG.A00(ucg, C59831TyN.A00(tuxBju, 10), tuxBju.A01, tuxBju.A00);
    }

    @Override // p000X.UCY
    public int BkJ(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        return interfaceC60139UAf.BkH(i);
    }

    @Override // p000X.UCY
    public int BkM(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        return this.A00 == EnumC56736STt.A03 ? interfaceC60139UAf.BkK(i) : interfaceC60139UAf.Biz(i);
    }
}
