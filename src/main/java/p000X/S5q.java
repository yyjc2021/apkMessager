package p000X;

import androidx.compose.p002ui.unit.Constraints;

/* loaded from: classes11.dex */
public final class S5q extends AbstractC58722TbZ implements UCY {
    public float A00;
    public float A01;

    @Override // p000X.UCY
    public int Biy(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        int iBiw = interfaceC60139UAf.Biw(i);
        float f = this.A00;
        int iCsv = !Float.isNaN(f) ? interfaceC60176UCg.Csv(f) : 0;
        return iBiw < iCsv ? iCsv : iBiw;
    }

    @Override // p000X.UCY
    public int Bj1(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        int iBiz = interfaceC60139UAf.Biz(i);
        float f = this.A01;
        int iCsv = !Float.isNaN(f) ? interfaceC60176UCg.Csv(f) : 0;
        return iBiz < iCsv ? iCsv : iBiz;
    }

    @Override // p000X.UCY
    public InterfaceC60141UAh Bjt(UCI uci, UCG ucg, long j) {
        int iA03;
        int iA02;
        float f = this.A01;
        if (Float.isNaN(f) || Constraints.A03(j) != 0) {
            iA03 = Constraints.A03(j);
        } else {
            int iCsv = ucg.Csv(f);
            iA03 = Constraints.A01(j);
            if (iCsv < 0) {
                iCsv = 0;
            }
            if (iCsv <= iA03) {
                iA03 = iCsv;
            }
        }
        int iA01 = Constraints.A01(j);
        float f2 = this.A00;
        if (Float.isNaN(f2) || Constraints.A02(j) != 0) {
            iA02 = Constraints.A02(j);
        } else {
            int iCsv2 = ucg.Csv(f2);
            iA02 = Constraints.A00(j);
            int i = iCsv2 >= 0 ? iCsv2 : 0;
            if (i <= iA02) {
                iA02 = i;
            }
        }
        TUX tuxBju = uci.Bju(TVn.A05(iA03, iA01, iA02, Constraints.A00(j)));
        return UCG.A00(ucg, C59831TyN.A00(tuxBju, 12), tuxBju.A01, tuxBju.A00);
    }

    @Override // p000X.UCY
    public int BkJ(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        int iBkH = interfaceC60139UAf.BkH(i);
        float f = this.A00;
        int iCsv = !Float.isNaN(f) ? interfaceC60176UCg.Csv(f) : 0;
        return iBkH < iCsv ? iCsv : iBkH;
    }

    @Override // p000X.UCY
    public int BkM(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        int iBkK = interfaceC60139UAf.BkK(i);
        float f = this.A01;
        int iCsv = !Float.isNaN(f) ? interfaceC60176UCg.Csv(f) : 0;
        return iBkK < iCsv ? iCsv : iBkK;
    }
}
