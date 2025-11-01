package p000X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.R7x, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54490R7x implements InterfaceC55913RsF {
    @Override // p000X.InterfaceC55913RsF
    public C53467QIr AfA(PfD pfD, PfD pfD2, List list, List list2, List list3, int i, int i2, int i3) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (list2 == null || list2.isEmpty()) {
            arrayListA0t.addAll(list3);
        } else {
            for (Object obj : list2) {
                if (list3.contains(obj)) {
                    arrayListA0t.add(obj);
                }
            }
        }
        List listA00 = AbstractC58512TKh.A00(AbstractC58512TKh.A01, arrayListA0t);
        Collections.sort(listA00, new RX9(this, 2));
        C53992Qki c53992Qki = null;
        C53992Qki c53992Qki2 = listA00.size() == 1 ? (C53992Qki) C18N.A0p(listA00) : null;
        PfD pfD3 = PfD.HIGH;
        if (pfD2.equals(pfD3)) {
            c53992Qki2 = (C53992Qki) AbstractC50864Ofz.A0z(listA00);
        } else if (pfD2.equals(PfD.MEDIUM)) {
            int iA00 = C53992Qki.A00((C53992Qki) AbstractC50864Ofz.A0z(listA00)) / 2;
            int size = listA00.size();
            do {
                size--;
                if (size < 0) {
                    break;
                }
                c53992Qki2 = (C53992Qki) listA00.get(size);
            } while (C53992Qki.A00(c53992Qki2) > iA00);
        } else if (pfD2.equals(PfD.LOW)) {
            int iA002 = C53992Qki.A00((C53992Qki) AbstractC50864Ofz.A0z(listA00)) / 3;
            int size2 = listA00.size();
            do {
                size2--;
                if (size2 < 0) {
                    break;
                }
                c53992Qki2 = (C53992Qki) listA00.get(size2);
            } while (C53992Qki.A00(c53992Qki2) > iA002);
        }
        C06D.A02(c53992Qki2);
        List listA002 = AbstractC58512TKh.A00(AbstractC58512TKh.A00, list);
        ArrayList arrayListA0v = AnonymousClass001.A0v(listA002);
        if (arrayListA0v.isEmpty()) {
            arrayListA0v.addAll(listA002);
        }
        Collections.sort(arrayListA0v, new RX9(this, 3));
        if (pfD.equals(pfD3)) {
            c53992Qki = (C53992Qki) arrayListA0v.get(arrayListA0v.size() - 1);
        } else if (pfD.equals(PfD.MEDIUM)) {
            int size3 = arrayListA0v.size();
            do {
                size3--;
                if (size3 < 0) {
                    break;
                }
                c53992Qki = (C53992Qki) arrayListA0v.get(size3);
            } while (C53992Qki.A00(c53992Qki) > 2097152);
        } else if (pfD.equals(PfD.LOW)) {
            int size4 = arrayListA0v.size();
            do {
                size4--;
                if (size4 < 0) {
                    break;
                }
                c53992Qki = (C53992Qki) arrayListA0v.get(size4);
            } while (C53992Qki.A00(c53992Qki) > 1048576);
        }
        return new C53467QIr(c53992Qki2, c53992Qki, c53992Qki2);
    }

    @Override // p000X.InterfaceC55913RsF
    public C53467QIr B5Q(List list, List list2, int i, int i2, int i3) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC55913RsF
    public C53467QIr B76(List list, int i, int i2, int i3) {
        float f;
        float f2;
        float fA02 = AbstractC50866Og1.A02(i, i2);
        Iterator it = list.iterator();
        int i4 = 0;
        C53992Qki c53992Qki = null;
        while (it.hasNext()) {
            C53992Qki c53992Qki2 = (C53992Qki) it.next();
            int i5 = c53992Qki2.A02;
            int i6 = c53992Qki2.A01;
            if (fA02 < AbstractC50866Og1.A02(i5, i6)) {
                f2 = i6;
                f = f2 * fA02;
            } else {
                f = i5;
                f2 = f / fA02;
            }
            int i7 = (int) (f * f2);
            if (i7 > i4) {
                c53992Qki = c53992Qki2;
                i4 = i7;
            }
        }
        return new C53467QIr(c53992Qki, null, null);
    }

    @Override // p000X.InterfaceC55913RsF
    public C53467QIr BNM(List list, List list2, int i, int i2, int i3) {
        throw AnonymousClass001.A0p();
    }
}
