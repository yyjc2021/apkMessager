package p000X;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.PQh */
/* loaded from: classes10.dex */
public final class C51972PQh extends QMF {
    public static final Class A00 = Collections.unmodifiableList(Collections.emptyList()).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    public static List A00(Object obj, int i, long j) {
        AbstractList abstractListA1C;
        ArrayList arrayListA0u;
        List list = (List) AbstractC53787QbF.A00(obj, j);
        if (list.isEmpty()) {
            if (list instanceof InterfaceC56203Ry4) {
                InterfaceC56203Ry4 interfaceC56203Ry4 = PPL.A01;
                ArrayList arrayListA0u2 = AnonymousClass001.A0u(i);
                PPL ppl = new PPL(true);
                ppl.A00 = arrayListA0u2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0u = ppl;
            } else {
                arrayListA0u = AnonymousClass001.A0u(i);
            }
            C54078Qo3.A05(obj, j, arrayListA0u);
            return arrayListA0u;
        }
        if (ECK.A1b(A00, list)) {
            abstractListA1C = AbstractC50864Ofz.A1C(list, i);
        } else {
            if (!(list instanceof C55218Rci)) {
                return list;
            }
            InterfaceC56203Ry4 interfaceC56203Ry42 = PPL.A01;
            ArrayList arrayListA1C = AbstractC50864Ofz.A1C(list, i);
            PPL ppl2 = new PPL(true);
            ppl2.A00 = arrayListA1C;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            abstractListA1C = ppl2;
        }
        abstractListA1C.addAll(list);
        C54078Qo3.A05(obj, j, abstractListA1C);
        return abstractListA1C;
    }
}
