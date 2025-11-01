package p000X;

import java.util.Iterator;
import java.util.List;

/* renamed from: X.R7y */
/* loaded from: classes10.dex */
public final class C54491R7y implements InterfaceC55913RsF {
    @Override // p000X.InterfaceC55913RsF
    public C53467QIr AfA(PfD pfD, PfD pfD2, List list, List list2, List list3, int i, int i2, int i3) {
        throw AnonymousClass001.A0q("Only photo mode is used");
    }

    @Override // p000X.InterfaceC55913RsF
    public C53467QIr B5Q(List list, List list2, int i, int i2, int i3) {
        C24750yX.A0I(list, list2);
        int i4 = 0;
        C53992Qki c53992Qki = (C53992Qki) list.get(0);
        Iterator it = list.iterator();
        C53992Qki c53992Qki2 = null;
        int i5 = 0;
        while (it.hasNext()) {
            C53992Qki c53992Qki3 = (C53992Qki) it.next();
            int i6 = c53992Qki3.A02;
            int i7 = c53992Qki3.A01;
            int i8 = i6 * i7;
            if (AbstractC165607oQ.A01(i6 / i7, 4.0f / 3.0f) <= 0.05f && i8 > i4) {
                c53992Qki2 = c53992Qki3;
                i4 = i8;
            } else if (i8 > i5) {
                c53992Qki = c53992Qki3;
                i5 = i8;
            }
        }
        if (c53992Qki2 != null) {
            c53992Qki = c53992Qki2;
        }
        int i9 = i * i2;
        Iterator it2 = list2.iterator();
        C53992Qki c53992Qki4 = null;
        int i10 = Integer.MAX_VALUE;
        while (it2.hasNext()) {
            C53992Qki c53992Qki5 = (C53992Qki) it2.next();
            int i11 = c53992Qki5.A02;
            int i12 = c53992Qki5.A01;
            int iA0D = AbstractC36435HSq.A0D(i9, i11 * i12);
            if (iA0D < i10) {
                if (AbstractC165607oQ.A01(i11 / i12, c53992Qki.A02 / c53992Qki.A01) <= 0.05f) {
                    c53992Qki4 = c53992Qki5;
                    i10 = iA0D;
                }
            }
        }
        return new C53467QIr(c53992Qki4, c53992Qki, null);
    }

    @Override // p000X.InterfaceC55913RsF
    public C53467QIr B76(List list, int i, int i2, int i3) {
        throw AnonymousClass001.A0q("Only photo mode is used");
    }

    @Override // p000X.InterfaceC55913RsF
    public C53467QIr BNM(List list, List list2, int i, int i2, int i3) {
        throw AnonymousClass001.A0q("Only photo mode is used");
    }
}
