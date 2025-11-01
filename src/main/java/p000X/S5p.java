package p000X;

import androidx.compose.p002ui.unit.Constraints;

/* loaded from: classes11.dex */
public final class S5p extends AbstractC58722TbZ implements UCY {
    public float A00;
    public Integer A01;

    @Override // p000X.UCY
    public /* synthetic */ int Biy(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        return TSV.A00(interfaceC60139UAf, interfaceC60176UCg, this, i);
    }

    @Override // p000X.UCY
    public /* synthetic */ int Bj1(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        return TSV.A01(interfaceC60139UAf, interfaceC60176UCg, this, i);
    }

    @Override // p000X.UCY
    public InterfaceC60141UAh Bjt(UCI uci, UCG ucg, long j) {
        int iA03;
        int iA01;
        int iA02;
        int iA00;
        if (!Constraints.A06(j) || this.A01 == C0RG.A00) {
            iA03 = Constraints.A03(j);
            iA01 = Constraints.A01(j);
        } else {
            iA03 = Constraints.A01(j);
            int iA0A = AbstractC36435HSq.A0A(iA03, this.A00);
            int iA032 = Constraints.A03(j);
            if (iA0A < iA032) {
                iA0A = iA032;
            }
            if (iA0A <= iA03) {
                iA03 = iA0A;
            }
            iA01 = iA03;
        }
        if (!Constraints.A05(j) || this.A01 == C0RG.A01) {
            iA02 = Constraints.A02(j);
            iA00 = Constraints.A00(j);
        } else {
            iA02 = Constraints.A00(j);
            int iA0A2 = AbstractC36435HSq.A0A(iA02, this.A00);
            int iA022 = Constraints.A02(j);
            if (iA0A2 < iA022) {
                iA0A2 = iA022;
            }
            if (iA0A2 <= iA02) {
                iA02 = iA0A2;
            }
            iA00 = iA02;
        }
        TUX tuxBju = uci.Bju(TVn.A05(iA03, iA01, iA02, iA00));
        return UCG.A00(ucg, C59831TyN.A00(tuxBju, 9), tuxBju.A01, tuxBju.A00);
    }

    @Override // p000X.UCY
    public /* synthetic */ int BkJ(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        return TSV.A02(interfaceC60139UAf, interfaceC60176UCg, this, i);
    }

    @Override // p000X.UCY
    public /* synthetic */ int BkM(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        return TSV.A03(interfaceC60139UAf, interfaceC60176UCg, this, i);
    }
}
