package p000X;

/* renamed from: X.P2q, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51785P2q extends R6O {
    public QYK A00;
    public R6I A01;
    public R6I A02;
    public boolean A03;

    public static InterfaceC55999Ru2 A00(InterfaceC55992Rtt interfaceC55992Rtt, QjH qjH, InterfaceC55999Ru2 interfaceC55999Ru2, AbstractC54072Qnj abstractC54072Qnj, C51785P2q c51785P2q, Integer num, Integer num2, int i) {
        C53554QNu c53554QNuBOC = interfaceC55999Ru2.BOC();
        if (c53554QNuBOC == null) {
            c51785P2q.A00.A00(PhV.A0o);
            return interfaceC55999Ru2;
        }
        int iIntValue = num != null ? num.intValue() : c53554QNuBOC.A01;
        int iIntValue2 = num2 != null ? num2.intValue() : c53554QNuBOC.A00;
        R6I r6i = c51785P2q.A01;
        if (r6i == null) {
            QYK qyk = c51785P2q.A00;
            C51793P2y c51793P2y = new C51793P2y();
            if (abstractC54072Qnj == null) {
                abstractC54072Qnj = new C51788P2t();
            }
            R6I r6i2 = new R6I(qyk, c51793P2y, abstractC54072Qnj);
            c51785P2q.A01 = r6i2;
            r6i2.A02(iIntValue, iIntValue2, interfaceC55999Ru2.Ajq());
            c51785P2q.A01.AAP(interfaceC55992Rtt);
        } else {
            r6i.A02(iIntValue, iIntValue2, interfaceC55999Ru2.Ajq());
        }
        if (num != null || num2 != null) {
            c51785P2q.A01.A03 = true;
        }
        if (i != 0) {
            c51785P2q.A01.CxS(i);
        }
        c51785P2q.A03().A00(qjH.A01(), interfaceC55999Ru2, c51785P2q.A01);
        return c51785P2q.A01.A0A;
    }
}
