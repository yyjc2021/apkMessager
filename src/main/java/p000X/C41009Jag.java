package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: X.Jag, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41009Jag {
    public static final BTF A00(List list, List list2) {
        C24750yX.A0G(list, 0);
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(list2));
        for (Object obj : list2) {
            linkedHashMapA0s.put(((J46) obj).A02, obj);
        }
        ArrayList arrayListA1S = AnonymousClass177.A1S(list);
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            C36550HYd c36550HYd = (C36550HYd) it.next();
            J46 j46 = (J46) linkedHashMapA0s.get(c36550HYd.A02);
            if (j46 != null) {
                i++;
                c36550HYd = new C36550HYd(j46.A01, j46.A02);
            }
            arrayListA1S.add(c36550HYd);
        }
        return new BTF(i, 1, arrayListA1S);
    }
}
