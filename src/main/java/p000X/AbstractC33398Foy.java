package p000X;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Foy, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33398Foy {
    public static final HashMap A00(List list) {
        HashMap mapA0w = AnonymousClass001.A0w();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                int iA04 = AbstractC18130li.A04(strA0h, ':', 0);
                if (iA04 >= 0) {
                    mapA0w.put(C24750yX.A05(strA0h, 0, iA04), AbstractC93734aB.A18(strA0h, iA04 + 1));
                } else {
                    mapA0w.put(strA0h, "");
                }
            }
        }
        return mapA0w;
    }
}
