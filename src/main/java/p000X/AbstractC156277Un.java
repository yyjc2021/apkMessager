package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: X.7Un, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC156277Un {
    public static final LinkedHashMap A00(List list) {
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        if (list != null) {
            String str = MJX.A0B.value;
            ArrayList arrayListA1R = AnonymousClass177.A1R(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayListA1R.add(((C7TU) it.next()).A08());
            }
            linkedHashMapA10.put(str, arrayListA1R);
        }
        return linkedHashMapA10;
    }
}
