package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.JqL, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41840JqL {
    public static final int[] A00 = {63, 66, 65, 62};
    public static final int[] A01 = {82, 84, 83, 80};
    public static final int[] A03 = {68, 70, 69, 67};
    public static final int[] A02 = {75, 76, 74, 73};

    public static AbstractC41993JtO A00(AbstractC41993JtO abstractC41993JtO, L02 l02, C118825ig c118825ig, List list, char c) {
        L02 l02B0l;
        Iterator it = list.iterator();
        ArrayList arrayListA0u = null;
        while (it.hasNext()) {
            L02 l02A14 = AbstractC36435HSq.A14(it);
            int[] iArrA01 = AbstractC41992JtN.A01(l02A14.BGX());
            if (iArrA01 != null && (l02B0l = l02A14.B0l(iArrA01[c])) != null) {
                AbstractC41993JtO abstractC41993JtOA04 = C36597Ha8.A04(l02B0l, c118825ig);
                if (abstractC41993JtO == null) {
                    abstractC41993JtO = abstractC41993JtOA04;
                } else {
                    if (arrayListA0u == null) {
                        arrayListA0u = AnonymousClass001.A0u(3);
                        arrayListA0u.add(abstractC41993JtO);
                    }
                    arrayListA0u.add(abstractC41993JtOA04);
                }
            }
        }
        if (arrayListA0u == null) {
            return abstractC41993JtO;
        }
        C38851IbJ c38851IbJ = new C38851IbJ(l02, c118825ig);
        c38851IbJ.A00 = arrayListA0u;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38851IbJ;
    }

    public static L02 A01(List list, int i) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (AbstractC36435HSq.A15(list, i2).BGX() == i) {
                return AbstractC36435HSq.A15(list, i2);
            }
        }
        return null;
    }
}
