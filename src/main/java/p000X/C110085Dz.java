package p000X;

import com.google.common.collect.ImmutableMap;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.5Dz */
/* loaded from: classes4.dex */
public final class C110085Dz {
    public ImmutableMap A00;

    public static void A00(Set set) {
        C0SN c0snA0A = AbstractC93744aC.A0A();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            InterfaceC163567kf interfaceC163567kf = (InterfaceC163567kf) it.next();
            Class clsBH9 = interfaceC163567kf.BH9();
            if (c0snA0A.contains(clsBH9)) {
                throw C18O.A0T("%s specifies a duplicate item type %s", new Object[]{interfaceC163567kf, clsBH9});
            }
            c0snA0A.add(clsBH9);
        }
    }
}
