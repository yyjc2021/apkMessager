package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Hbf */
/* loaded from: classes8.dex */
public abstract class AbstractC36692Hbf {
    @NeverInline
    public static HTZ A00(HTZ htz, HTZ htz2, Object obj, int i) {
        HTZ htz3 = htz;
        if (htz == htz2 && AbstractC36679HbS.A00(HTZ.A01(htz2, i), obj)) {
            return htz;
        }
        if (htz == htz2) {
            int i2 = htz2.A04;
            htz3 = new HTZ(htz2.A01, htz2.A02, htz2, htz2, htz2.A0A, i2);
        }
        htz3.A06.put(i, obj);
        return htz3;
    }

    public static HTZ A01(HTZ htz, List list, int i) {
        if (list != null) {
            if (i < list.size()) {
                HTZ htz2 = (HTZ) list.get(i);
                if (htz2.A04 == htz.A04) {
                    return htz2;
                }
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                HTZ htz3 = (HTZ) it.next();
                if (htz3.A04 == htz.A04) {
                    return htz3;
                }
            }
        }
        return null;
    }

    public static String A02(HTZ htz) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        String id = htz.getId();
        if (id != null) {
            sbA0k.append(" id: ");
            sbA0k.append(id);
        }
        List list = htz.A0A;
        if (list != null && !list.isEmpty()) {
            sbA0k.append(" keyPath: ");
            sbA0k.append(C18N.A0p(list));
            for (int i = 1; i < list.size(); i++) {
                sbA0k.append("/");
                sbA0k.append(list.get(i));
            }
        }
        sbA0k.append(" styleId: ");
        return AbstractC93734aB.A1A(sbA0k, htz.A05);
    }
}
