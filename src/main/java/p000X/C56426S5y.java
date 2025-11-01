package p000X;

import androidx.compose.p002ui.unit.Constraints;

/* renamed from: X.S5y, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56426S5y extends AbstractC58722TbZ implements UCY {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public boolean A04;

    /* JADX WARN: Removed duplicated region for block: B:32:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final long A00(InterfaceC60178UCi interfaceC60178UCi) {
        int iCsv;
        int iCsv2;
        int iCsv3;
        float f = this.A01;
        int i = 0;
        if (Float.isNaN(f)) {
            iCsv = Integer.MAX_VALUE;
        } else {
            iCsv = interfaceC60178UCi.Csv(f);
            if (iCsv < 0) {
                iCsv = 0;
            }
        }
        float f2 = this.A00;
        if (Float.isNaN(f2)) {
            iCsv2 = Integer.MAX_VALUE;
        } else {
            iCsv2 = interfaceC60178UCi.Csv(f2);
            if (iCsv2 < 0) {
                iCsv2 = 0;
            }
        }
        float f3 = this.A03;
        if (Float.isNaN(f3) || (iCsv3 = interfaceC60178UCi.Csv(f3)) < 0) {
            iCsv3 = 0;
        } else if (iCsv3 > iCsv) {
            iCsv3 = iCsv;
        } else if (iCsv3 == Integer.MAX_VALUE) {
        }
        float f4 = this.A02;
        if (!Float.isNaN(f4)) {
            int iCsv4 = interfaceC60178UCi.Csv(f4);
            if (iCsv4 < 0) {
                iCsv4 = 0;
            } else if (iCsv4 > iCsv2) {
                iCsv4 = iCsv2;
            } else if (iCsv4 != Integer.MAX_VALUE) {
            }
            i = iCsv4;
        }
        return TVn.A05(iCsv3, iCsv, i, iCsv2);
    }

    @Override // p000X.UCY
    public int Biy(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        long jA00 = A00(interfaceC60176UCg);
        if (Constraints.A07(jA00)) {
            return Constraints.A00(jA00);
        }
        if (!this.A04) {
            i = TVn.A02(jA00, i);
        }
        return TVn.A01(jA00, interfaceC60139UAf.Biw(i));
    }

    @Override // p000X.UCY
    public int Bj1(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        long jA00 = A00(interfaceC60176UCg);
        if (Constraints.A08(jA00)) {
            return Constraints.A01(jA00);
        }
        if (!this.A04) {
            i = TVn.A01(jA00, i);
        }
        return TVn.A02(jA00, interfaceC60139UAf.Biz(i));
    }

    @Override // p000X.UCY
    public InterfaceC60141UAh Bjt(UCI uci, UCG ucg, long j) {
        int iA03;
        int iA01;
        int iA02;
        int iA00;
        long jA05;
        long jA00 = A00(ucg);
        if (this.A04) {
            jA05 = TVn.A09(j, jA00);
        } else {
            if (Float.isNaN(this.A03)) {
                iA03 = Constraints.A03(j);
                int iA012 = Constraints.A01(jA00);
                if (iA03 > iA012) {
                    iA03 = iA012;
                }
            } else {
                iA03 = Constraints.A03(jA00);
            }
            if (Float.isNaN(this.A01)) {
                iA01 = Constraints.A01(j);
                int iA032 = Constraints.A03(jA00);
                if (iA01 < iA032) {
                    iA01 = iA032;
                }
            } else {
                iA01 = Constraints.A01(jA00);
            }
            if (Float.isNaN(this.A02)) {
                iA02 = Constraints.A02(j);
                int iA002 = Constraints.A00(jA00);
                if (iA02 > iA002) {
                    iA02 = iA002;
                }
            } else {
                iA02 = Constraints.A02(jA00);
            }
            if (Float.isNaN(this.A00)) {
                iA00 = Constraints.A00(j);
                int iA022 = Constraints.A02(jA00);
                if (iA00 < iA022) {
                    iA00 = iA022;
                }
            } else {
                iA00 = Constraints.A00(jA00);
            }
            jA05 = TVn.A05(iA03, iA01, iA02, iA00);
        }
        TUX tuxBju = uci.Bju(jA05);
        return UCG.A00(ucg, C59831TyN.A00(tuxBju, 11), tuxBju.A01, tuxBju.A00);
    }

    @Override // p000X.UCY
    public int BkJ(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        long jA00 = A00(interfaceC60176UCg);
        if (Constraints.A07(jA00)) {
            return Constraints.A00(jA00);
        }
        if (!this.A04) {
            i = TVn.A02(jA00, i);
        }
        return TVn.A01(jA00, interfaceC60139UAf.BkH(i));
    }

    @Override // p000X.UCY
    public int BkM(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        long jA00 = A00(interfaceC60176UCg);
        if (Constraints.A08(jA00)) {
            return Constraints.A01(jA00);
        }
        if (!this.A04) {
            i = TVn.A01(jA00, i);
        }
        return TVn.A02(jA00, interfaceC60139UAf.BkK(i));
    }
}
