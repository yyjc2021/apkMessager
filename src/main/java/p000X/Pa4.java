package p000X;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class Pa4 extends QMH {
    public static final Class A00 = Collections.unmodifiableList(Collections.emptyList()).getClass();

    public static List A00(Object obj, int i, long j) {
        AbstractList abstractListA1C;
        List listBkp;
        List list = (List) AbstractC51184OmA.A00(obj, j);
        if (list.isEmpty()) {
            if (list instanceof InterfaceC56205Ry6) {
                InterfaceC56205Ry6 interfaceC56205Ry6 = PTM.A01;
                ArrayList arrayListA0u = AnonymousClass001.A0u(i);
                PTM ptm = new PTM(true);
                ptm.A00 = arrayListA0u;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                listBkp = ptm;
            } else {
                listBkp = ((list instanceof InterfaceC55590Rkx) && (list instanceof InterfaceC56206RyA)) ? ((InterfaceC56206RyA) list).Bkp(i) : AnonymousClass001.A0u(i);
            }
            C51188OmG.A05(obj, j, listBkp);
            return listBkp;
        }
        if (ECK.A1b(A00, list)) {
            abstractListA1C = AbstractC50864Ofz.A1C(list, i);
        } else {
            if (!(list instanceof C55221Rcl)) {
                if ((list instanceof InterfaceC55590Rkx) && (list instanceof InterfaceC56206RyA)) {
                    InterfaceC56206RyA interfaceC56206RyA = (InterfaceC56206RyA) list;
                    if (!((AbstractC51190OmI) interfaceC56206RyA).A00) {
                        InterfaceC56206RyA interfaceC56206RyABkp = interfaceC56206RyA.Bkp(list.size() + i);
                        C51188OmG.A05(obj, j, interfaceC56206RyABkp);
                        return interfaceC56206RyABkp;
                    }
                }
                return list;
            }
            InterfaceC56205Ry6 interfaceC56205Ry62 = PTM.A01;
            ArrayList arrayListA1C = AbstractC50864Ofz.A1C(list, i);
            PTM ptm2 = new PTM(true);
            ptm2.A00 = arrayListA1C;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            abstractListA1C = ptm2;
        }
        abstractListA1C.addAll(list);
        C51188OmG.A05(obj, j, abstractListA1C);
        return abstractListA1C;
    }
}
