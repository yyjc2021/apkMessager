package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.9vR */
/* loaded from: classes5.dex */
public final class C208499vR {
    public final /* synthetic */ A6J A00;

    public C208499vR(A6J a6j) {
        this.A00 = a6j;
    }

    public void A00(C174378Ce c174378Ce, C174378Ce c174378Ce2, C174378Ce c174378Ce3) {
        A6J a6j = this.A00;
        InterfaceC22263Aij interfaceC22263Aij = a6j.A07;
        if (interfaceC22263Aij != null) {
            a6j.A08 = new C207249sY(c174378Ce, c174378Ce2, c174378Ce3);
            a6j.A0B = interfaceC22263Aij.Adb();
            a6j.A0I = c174378Ce;
            A6J.A02(a6j);
            A6J.A01(a6j);
            InterfaceC22256Aic interfaceC22256Aic = a6j.A0N;
            if (interfaceC22256Aic != null) {
                C200899g2 c200899g2 = a6j.A0E;
                boolean zCq8 = interfaceC22256Aic.Cq8();
                AHG ahg = new AHG();
                ahg.A00 = zCq8;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c200899g2.A00(ahg);
            }
            InterfaceC22256Aic interfaceC22256Aic2 = a6j.A0N;
            if (interfaceC22256Aic2 != null) {
                a6j.A0E.A00(new AHR(interfaceC22256Aic2.B7D(), a6j.A0N.B73()));
            }
            a6j.A0E.A00(new AHQ(a6j.A0B.ordinal() != 1 ? C0RG.A00 : C0RG.A01));
            AHS ahsA08 = a6j.A08();
            if (ahsA08 != null) {
                a6j.A0E.A00(ahsA08);
            }
        }
    }
}
