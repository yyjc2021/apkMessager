package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class R81 implements InterfaceC55913RsF {
    public C8CW A00;

    private final C53467QIr A00(List list, List list2, List list3, int i) {
        C8CW c8cw = this.A00;
        int iA01 = C8CW.A01(c8cw, i);
        int iA00 = C8CW.A00(c8cw, i);
        C174378Ce c174378CeA00 = AbstractC52986Pwo.A00(A01(list), iA01, iA00);
        C174378Ce c174378CeA002 = AbstractC52986Pwo.A00(A01(list2), iA01, iA00);
        C174378Ce c174378CeA003 = AbstractC52986Pwo.A00(A01(list3), iA01, iA00);
        return new C53467QIr(new C53992Qki(c174378CeA00.A01, c174378CeA00.A00), new C53992Qki(c174378CeA002.A01, c174378CeA002.A00), new C53992Qki(c174378CeA003.A01, c174378CeA003.A00));
    }

    public static final ArrayList A01(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C53992Qki c53992Qki = (C53992Qki) it.next();
            arrayListA0t.add(new C174378Ce(c53992Qki.A02, c53992Qki.A01));
        }
        return arrayListA0t;
    }

    @Override // p000X.InterfaceC55913RsF
    public C53467QIr AfA(PfD pfD, PfD pfD2, List list, List list2, List list3, int i, int i2, int i3) {
        AbstractC93764aE.A13(list, list2, list3);
        return A00(list, list2, list3, i3);
    }

    @Override // p000X.InterfaceC55913RsF
    public C53467QIr B5Q(List list, List list2, int i, int i2, int i3) {
        C24750yX.A0I(list, list2);
        return A00(list, null, list2, i3);
    }

    @Override // p000X.InterfaceC55913RsF
    public C53467QIr B76(List list, int i, int i2, int i3) {
        C24750yX.A0G(list, 0);
        return A00(null, null, list, i3);
    }

    @Override // p000X.InterfaceC55913RsF
    public C53467QIr BNM(List list, List list2, int i, int i2, int i3) {
        C24750yX.A0I(list, list2);
        return A00(null, list, list2, i3);
    }
}
