package p000X;

import java.util.LinkedList;

/* renamed from: X.Jlp */
/* loaded from: classes8.dex */
public final class C41688Jlp {
    public InterfaceC880948m A00;
    public final LinkedList A01;
    public final C4D0 A02;
    public final InterfaceC17500kW A03;
    public final C0WC A04;

    public C41688Jlp(C4D0 c4d0) {
        this.A02 = c4d0;
        C0VW c0vwA00 = AbstractC07270Ab.A00(null);
        this.A04 = c0vwA00;
        this.A03 = AbstractC22352AkD.A0z(c0vwA00);
        this.A01 = C18N.A11();
    }

    public static final void A00(C41741Jmm c41741Jmm, C41688Jlp c41688Jlp) {
        c41688Jlp.A04.DG3(c41741Jmm);
        InterfaceC880948m interfaceC880948m = c41688Jlp.A00;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        c41688Jlp.A00 = AbstractC42681u7.A02(null, null, new C43334Kdb(c41688Jlp, null, 41), c41688Jlp.A02, 3);
    }

    public final void A01(C41741Jmm c41741Jmm) {
        LinkedList linkedList = this.A01;
        boolean zIsEmpty = linkedList.isEmpty();
        linkedList.add(c41741Jmm);
        if (zIsEmpty) {
            A00(c41741Jmm, this);
        }
    }
}
