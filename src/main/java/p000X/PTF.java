package p000X;

import com.google.protobuf.UnsafeUtil;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class PTF extends QMG {
    public static final Class A00 = Collections.unmodifiableList(Collections.emptyList()).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    public static List A00(Object obj, int i, long j) {
        AbstractList abstractListA1C;
        ArrayList arrayListA0u;
        List list = (List) AbstractC53788QbG.A00(obj, j);
        if (list.isEmpty()) {
            if (list instanceof InterfaceC56204Ry5) {
                InterfaceC56204Ry5 interfaceC56204Ry5 = C51993PRi.A01;
                ArrayList arrayListA0u2 = AnonymousClass001.A0u(i);
                C51993PRi c51993PRi = new C51993PRi(true);
                c51993PRi.A00 = arrayListA0u2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0u = c51993PRi;
            } else {
                arrayListA0u = AnonymousClass001.A0u(i);
            }
            UnsafeUtil.A05(obj, j, arrayListA0u);
            return arrayListA0u;
        }
        if (ECK.A1b(A00, list)) {
            abstractListA1C = AbstractC50864Ofz.A1C(list, i);
        } else {
            if (!(list instanceof C55220Rck)) {
                return list;
            }
            InterfaceC56204Ry5 interfaceC56204Ry52 = C51993PRi.A01;
            ArrayList arrayListA1C = AbstractC50864Ofz.A1C(list, i);
            C51993PRi c51993PRi2 = new C51993PRi(true);
            c51993PRi2.A00 = arrayListA1C;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            abstractListA1C = c51993PRi2;
        }
        abstractListA1C.addAll(list);
        UnsafeUtil.A05(obj, j, abstractListA1C);
        return abstractListA1C;
    }
}
