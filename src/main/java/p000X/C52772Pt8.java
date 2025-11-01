package p000X;

import java.util.Iterator;
import java.util.Map;

/* renamed from: X.Pt8, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52772Pt8 {
    public long A00;
    public Map A01;
    public Map A02;
    public Map A03;

    public final void A00(PeI peI, float f) {
        if (f > 1.0f) {
            throw AnonymousClass001.A0L("Percentage must be smaller than 1.0");
        }
        Map map = this.A03;
        Iterator itA0u = C18O.A0u(map);
        float fA00 = 0.0f;
        while (itA0u.hasNext()) {
            fA00 += C18N.A00(itA0u.next());
        }
        if (fA00 + f > 1.0f) {
            throw AnonymousClass001.A0L("Total utilization percentage of all cache types exceed 100% ");
        }
        map.put(peI, Float.valueOf(f));
    }
}
