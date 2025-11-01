package p000X;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.CbP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26316CbP {
    public static final BQ7 A00(List list) {
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator it = list.iterator();
        int iMax = -1;
        int iMax2 = -1;
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            BRP brp = (BRP) it.next();
            int i = brp.A01;
            int i2 = brp.A00;
            if (brp.A04 != C0RG.A00) {
                z = true;
            } else {
                z2 = true;
            }
            Integer numValueOf = Integer.valueOf(i2);
            if (!linkedHashMapA10.containsKey(numValueOf)) {
                linkedHashMapA10.put(numValueOf, C18N.A10());
            }
            Map map = (Map) linkedHashMapA10.get(numValueOf);
            if (map != null) {
                C18N.A1M(brp, map, i);
            }
            iMax = Math.max(iMax, i2);
            iMax2 = Math.max(iMax2, i);
        }
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(C03S.A00(linkedHashMapA10.size()));
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
        while (itA10.hasNext()) {
            Map.Entry entry = (Map.Entry) itA10.next();
            linkedHashMapA0s.put(entry.getKey(), C05A.A0A((Map) entry.getValue()));
        }
        BQ7 bq7 = new BQ7();
        bq7.A02 = linkedHashMapA0s;
        bq7.A01 = iMax2 + 1;
        bq7.A00 = iMax + 1;
        bq7.A03 = z;
        bq7.A04 = z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bq7;
    }
}
