package p000X;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.JtJ */
/* loaded from: classes8.dex */
public final class C41988JtJ {
    public static final C41988JtJ A00 = new C41988JtJ();

    public static final void A00(C41988JtJ c41988JtJ, HTZ htz, Map map, float f) {
        if (htz.A05 != 17184) {
            if (!c41988JtJ.A02(htz, map)) {
                A01(htz, f);
                return;
            }
            List<HTZ> listA0J = htz.A0J();
            C24750yX.A0C(listA0J);
            for (HTZ htz2 : listA0J) {
                C41988JtJ c41988JtJ2 = A00;
                C24750yX.A0F(htz2);
                A00(c41988JtJ2, htz2, map, f);
            }
        }
    }

    public static final void A01(HTZ htz, float f) {
        Object next;
        List listAwH = htz.AwH(133);
        C24750yX.A0C(listAwH);
        Iterator it = listAwH.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((HTZ) next).A05 == 13688) {
                    break;
                }
            }
        }
        HTZ htz2 = (HTZ) next;
        (htz2 != null ? htz2.A06 : htz.A06).put(141, Float.valueOf(f));
    }

    private final boolean A02(HTZ htz, Map map) {
        Integer numValueOf = Integer.valueOf(htz.A04);
        boolean z = true;
        boolean z2 = true;
        if (map.containsKey(numValueOf)) {
            return C24750yX.areEqual(map.get(numValueOf), true);
        }
        if (htz.A05 != 17184) {
            Iterator it = htz.A0J().iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    z2 = false;
                    break;
                }
                if (A02(AbstractC22358AkJ.A0s(it), map)) {
                    break;
                }
            }
        }
        map.put(numValueOf, z2);
        return z;
    }
}
