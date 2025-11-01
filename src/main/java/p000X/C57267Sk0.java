package p000X;

import androidx.compose.p002ui.unit.Constraints;

/* renamed from: X.Sk0, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57267Sk0 {
    public static C57267Sk0 A07;
    public float A00;
    public float A01;
    public TNE A02;
    public TNE A03;
    public U6H A04;
    public InterfaceC60178UCi A05;
    public EnumC56738STv A06;

    public final long A00(long j, int i) {
        int iA02;
        float fArN = this.A01;
        float fArN2 = this.A00;
        if (Float.isNaN(fArN) || Float.isNaN(fArN2)) {
            String str = T8S.A00;
            TNE tne = this.A03;
            long jA06 = TVn.A06(0, Integer.MAX_VALUE, 0, Integer.MAX_VALUE);
            InterfaceC60178UCi interfaceC60178UCi = this.A05;
            U6H u6h = this.A04;
            C17700kr c17700kr = C17700kr.A00;
            fArN = new C58743Tbu(new C58745Tbw(tne, u6h, interfaceC60178UCi, str, c17700kr, c17700kr), 1, 1, jA06).ArN();
            fArN2 = new C58743Tbu(new C58745Tbw(tne, u6h, interfaceC60178UCi, T8S.A01, c17700kr, c17700kr), 2, 1, TVn.A06(0, Integer.MAX_VALUE, 0, Integer.MAX_VALUE)).ArN() - fArN;
            this.A01 = fArN;
            this.A00 = fArN2;
        }
        if (i != 1) {
            iA02 = Math.round(fArN + (fArN2 * (i - 1)));
            if (iA02 < 0) {
                iA02 = 0;
            }
            int iA00 = Constraints.A00(j);
            if (iA02 > iA00) {
                iA02 = iA00;
            }
        } else {
            iA02 = Constraints.A02(j);
        }
        return TVn.A05(Constraints.A03(j), Constraints.A01(j), iA02, Constraints.A00(j));
    }
}
