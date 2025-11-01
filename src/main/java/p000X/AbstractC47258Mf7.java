package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.Mf7 */
/* loaded from: classes9.dex */
public abstract class AbstractC47258Mf7 {
    public static final Set A00(String str) {
        List listA0w = C18O.A0w(str, ";", 0);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = listA0w.iterator();
        while (it.hasNext()) {
            String strA0r = AbstractC93744aC.A0r(AnonymousClass001.A0h(it));
            C24750yX.A0G(strA0r, 0);
            Object obj = AnonymousClass395.A00.get(strA0r);
            if (obj != null) {
                arrayListA0t.add(obj);
            }
        }
        return AbstractC12100Xa.A0x(arrayListA0t);
    }
}
